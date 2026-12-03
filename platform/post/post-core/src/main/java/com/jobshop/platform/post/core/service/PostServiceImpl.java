package com.jobshop.platform.post.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.sql.db.adapter.model.dto.SortingInfo;
import com.jobshop.lib.sql.db.adapter.model.filter.CreationFilter;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.platform.catalog.api.service.FieldService;
import com.jobshop.platform.catalog.api.service.JobTemplateService;
import com.jobshop.platform.catalog.api.service.QualificationService;
import com.jobshop.platform.catalog.api.service.SkillService;
import com.jobshop.platform.catalog.model.entity.Field;
import com.jobshop.platform.catalog.model.entity.JobTemplate;
import com.jobshop.platform.catalog.model.entity.Qualification;
import com.jobshop.platform.catalog.model.entity.Skill;
import com.jobshop.platform.catalog.model.generated.QualificationVTO;
import com.jobshop.platform.catalog.model.generated.SkillVTO;
import com.jobshop.platform.company.api.service.CompanyFieldService;
import com.jobshop.platform.company.api.service.CompanyService;
import com.jobshop.platform.company.api.service.EmployerService;
import com.jobshop.platform.company.model.entity.CompanyAdmin;
import com.jobshop.platform.company.model.entity.CompanyField;
import com.jobshop.platform.company.model.entity.CompanyProfile;
import com.jobshop.platform.company.model.entity.Employer;
import com.jobshop.platform.company.model.enums.CompanyErrors;
import com.jobshop.platform.file.proxy.service.FileMgtProxyService;
import com.jobshop.platform.post.api.repository.PostFieldRepository;
import com.jobshop.platform.post.api.repository.PostQualificationRepository;
import com.jobshop.platform.post.api.repository.PostRepository;
import com.jobshop.platform.post.api.repository.PostSkillRepository;
import com.jobshop.platform.post.api.service.PostService;
import com.jobshop.platform.post.core.mapper.PostMapper;
import com.jobshop.platform.post.model.entity.Post;
import com.jobshop.platform.post.model.entity.PostField;
import com.jobshop.platform.post.model.entity.PostQualification;
import com.jobshop.platform.post.model.entity.PostSkill;
import com.jobshop.platform.post.model.enums.PostErrors;
import com.jobshop.platform.post.model.enums.PostEvents;
import com.jobshop.platform.post.model.enums.PostOrderAttribute;
import com.jobshop.platform.post.model.enums.PostState;
import com.jobshop.platform.post.model.event.data.PostDeletedEventData;
import com.jobshop.platform.post.model.event.data.PostPublishedEventData;
import com.jobshop.platform.post.model.filter.PostSearchFilter;
import com.jobshop.platform.post.model.generated.PostDTO;
import com.jobshop.platform.post.model.generated.PostSearchPageVTO;
import com.jobshop.platform.post.model.generated.PostSearchRequest;
import com.jobshop.platform.post.model.generated.PostStatusVTO;
import com.jobshop.platform.post.model.generated.PostVTO;
import com.jobshop.platform.user.api.service.UserAccountService;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.enums.UserRoleType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@Service
@LogClass
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final PostFieldRepository postFieldRepository;
    private final PostSkillRepository postSkillRepository;
    private final PostQualificationRepository postQualificationRepository;
    private final CompanyService companyService;
    private final CompanyFieldService companyFieldService;
    private final EmployerService employerService;
    private final FieldService catalogFieldService;
    private final JobTemplateService jobTemplateService;
    private final SkillService catalogSkillService;
    private final QualificationService catalogQualificationService;
    private final UserAccountService userAccountService;
    private final SyncedUserAdapterService syncedUserAdapterService;
    private final ObjectProvider<MQClientService> mqClientServiceProvider;
    private final PostMapper postMapper;

    @Autowired(required = false)
    private FileMgtProxyService fileMgtProxyService;

    @Override
    @Transactional
    public PostVTO createPost(PostDTO dto) {
        Long callerUserId = syncedUserAdapterService.getCurrentUserId();
        Employer employer = employerService.getEmployerByUserIdValidated(callerUserId);
        CompanyField companyField = companyFieldService.getCompanyFieldValidated(dto.getCompanyFieldId());
        assertEmployerFieldAuthorized(employer.getId(), companyField.getId());

        CompanyAdmin companyAdmin = employer.getCompanyAdmin();
        CompanyProfile companyProfile = companyService.getOrCreateProfileByCompanyAdminId(companyAdmin.getId());
        JobTemplate template = dto.getJobTemplateId() != null
                ? jobTemplateService.getJobTemplateValidated(dto.getJobTemplateId())
                : null;

        Post savedPost = postRepository.insert(Post.builder()
                .companyAdminId(companyAdmin.getId())
                .companyProfileId(companyProfile.getId())
                .employerId(employer.getId())
                .title(dto.getTitle().trim())
                .description(trimOrNull(dto.getDescription()))
                .jobRequirements(trimOrNull(dto.getJobRequirements()))
                .location(trimOrNull(dto.getLocation()))
                .employmentType(trimOrNull(dto.getEmploymentType()))
                .experience(trimOrNull(dto.getExperience()))
                .imageUrl(trimOrNull(dto.getImageUrl()))
                .state(PostState.PUBLISHED)
                .build());

        postFieldRepository.insert(PostField.builder()
                .post(savedPost)
                .companyFieldId(companyField.getId())
                .fieldId(companyField.getField().getId())
                .jobTemplateId(template != null ? template.getId() : null)
                .build());

        List<PostSkill> savedSkills = persistPostSkills(savedPost, dto, template);
        List<PostQualification> savedQuals = persistPostQualifications(savedPost, dto, template);

        publishPostPublishedEvent(
                savedPost,
                savedSkills.stream().map(PostSkill::getSkillName).toList(),
                savedQuals.stream().map(PostQualification::getQualificationName).toList()
        );
        linkPostImageFidIfPresent(savedPost.getId(), savedPost.getImageUrl());

        return assemblePostVTOs(List.of(savedPost)).get(0);
    }

    @Override
    @Transactional(readOnly = true)
    public PostVTO getPostById(Long postId) {
        Post post = getPostValidated(postId);
        return assemblePostVTOs(List.of(post)).get(0);
    }

    @Override
    @Transactional
    public PostVTO updatePost(Long postId, PostDTO dto) {
        Post post = getPostValidated(postId);
        assertCallerOwnsPost(post);

        CompanyField companyField = companyFieldService.getCompanyFieldValidated(dto.getCompanyFieldId());
        if (!companyField.getCompanyAdmin().getId().equals(post.getCompanyAdminId())) {
            throw new BusinessException(PostErrors.EMPLOYER_FIELD_NOT_ASSIGNED, dto.getCompanyFieldId());
        }
        assertEmployerFieldAuthorized(post.getEmployerId(), companyField.getId());

        JobTemplate template = dto.getJobTemplateId() != null
                ? jobTemplateService.getJobTemplateValidated(dto.getJobTemplateId())
                : null;

        post.setTitle(dto.getTitle().trim());
        post.setDescription(trimOrNull(dto.getDescription()));
        post.setJobRequirements(trimOrNull(dto.getJobRequirements()));
        post.setLocation(trimOrNull(dto.getLocation()));
        post.setEmploymentType(trimOrNull(dto.getEmploymentType()));
        post.setExperience(trimOrNull(dto.getExperience()));
        post.setImageUrl(trimOrNull(dto.getImageUrl()));
        Post updatedPost = postRepository.update(post);

        PostField postField = postFieldRepository.selectByPostId(updatedPost.getId())
                .orElseGet(() -> PostField.builder().post(updatedPost).build());
        postField.setCompanyFieldId(companyField.getId());
        postField.setFieldId(companyField.getField().getId());
        postField.setJobTemplateId(template != null ? template.getId() : null);
        if (postField.getId() == null) {
            postFieldRepository.insert(postField);
        } else {
            postFieldRepository.update(postField);
        }

        List<PostSkill> savedSkills = persistPostSkills(updatedPost, dto, template);
        List<PostQualification> savedQuals = persistPostQualifications(updatedPost, dto, template);

        publishPostPublishedEvent(
                updatedPost,
                savedSkills.stream().map(PostSkill::getSkillName).toList(),
                savedQuals.stream().map(PostQualification::getQualificationName).toList()
        );
        linkPostImageFidIfPresent(updatedPost.getId(), updatedPost.getImageUrl());

        return assemblePostVTOs(List.of(updatedPost)).get(0);
    }

    private void linkPostImageFidIfPresent(Long postId, String imageUrl) {
        if (fileMgtProxyService == null || imageUrl == null || !imageUrl.matches("\\d{15}(\\d{3})?")) {
            return;
        }
        String baseFid = imageUrl.length() == 18 ? imageUrl.substring(0, 15) : imageUrl;
        fileMgtProxyService.updateFileUsage(2501, "POST_" + postId, List.of(baseFid));
    }

    @Override
    @Transactional
    public PostStatusVTO deletePost(Long postId) {
        Post post = getPostValidated(postId);
        assertCallerOwnsPost(post);

        post.getActivation().setIsActive(false);
        post.getSoftDeletion().setIsDeleted(true);
        post.setState(PostState.CLOSED);
        postRepository.update(post);

        MQClientService mq = mqClientServiceProvider.getIfAvailable();
        if (mq != null) {
            mq.sendTransactionalMessage(
                    PostEvents.POST_DELETED,
                    PostDeletedEventData.builder().postId(post.getId()).build()
            );
        } else {
            log.debug("MQClientService not registered; skipping POST_DELETED publication for postId={}", post.getId());
        }

        return PostStatusVTO.builder()
                .status(true)
                .message("Post deleted successfully")
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public PostSearchPageVTO searchPosts(PostSearchRequest request) {
        int page = request.getPage() != null ? Math.max(0, request.getPage()) : 0;
        int size = request.getSize() != null ? Math.min(Math.max(1, request.getSize()), 100) : 20;

        CreationFilter creationFilter = parseCreatedDateFilter(request.getCreatedDate());
        PostOrderAttribute orderAttr = resolveOrderAttribute(request.getOrderBy());
        OrderDirections orderDir = request.getOrderDir() != null ? request.getOrderDir() : OrderDirections.DESC;

        PostSearchFilter filter = PostSearchFilter.builder()
                .title(trimOrNull(request.getTitle()))
                .location(trimOrNull(request.getLocation()))
                .employmentType(trimOrNull(request.getEmploymentType()))
                .companyId(request.getCompanyId())
                .employerId(request.getEmployerId())
                .fieldId(request.getFieldId())
                .isDeleted(false)
                .creationFilter(creationFilter)
                .pagination(PaginationInfo.builder().pageNum(page).pageSize(size).build())
                .sorting(new SortingInfo<>(orderAttr, orderDir))
                .build();

        List<Post> rows = postRepository.selectAllByFilters(filter);
        long total = postRepository.countAllByFilters(filter);

        return PostSearchPageVTO.builder()
                .content(assemblePostVTOs(rows))
                .totalElements(total)
                .page(page)
                .size(size)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostVTO> getCompanyPosts(Long companyId) {
        companyService.getCompanyAdminValidated(companyId);
        return assemblePostVTOs(postRepository.selectActiveByCompanyAdminId(companyId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostVTO> getEmployerPosts(Long employerId) {
        employerService.getEmployerValidated(employerId);
        return assemblePostVTOs(postRepository.selectActiveByEmployerId(employerId));
    }

    @Override
    @Transactional(readOnly = true)
    public Post getPostValidated(Long postId) {
        if (postId == null) {
            throw new BusinessException(PostErrors.POST_NOT_FOUND, "null");
        }
        return postRepository.selectById(postId)
                .orElseThrow(() -> new BusinessException(PostErrors.POST_NOT_FOUND, postId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostVTO> getPostsByIds(Collection<Long> postIds) {
        return assemblePostVTOs(postRepository.selectByIds(postIds));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostSkill> getPostSkills(Long postId) {
        return postSkillRepository.selectByPostId(postId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostQualification> getPostQualifications(Long postId) {
        return postQualificationRepository.selectByPostId(postId);
    }

    @Override
    @Transactional(readOnly = true)
    public void assertCallerOwnsPost(Long postId) {
        Post post = getPostValidated(postId);
        assertCallerOwnsPost(post);
    }

    private void assertEmployerFieldAuthorized(Long employerId, Long companyFieldId) {
        try {
            employerService.assertEmployerAuthorizedForCompanyField(employerId, companyFieldId);
        } catch (BusinessException ex) {
            if (ex.getError() == CompanyErrors.EMPLOYER_FIELD_UNAUTHORIZED) {
                throw new BusinessException(ex, PostErrors.EMPLOYER_FIELD_NOT_ASSIGNED, companyFieldId);
            }
            throw ex;
        }
    }

    private void assertCallerOwnsPost(Post post) {
        User caller = userAccountService.getUserValidated(syncedUserAdapterService.getCurrentUserId());
        boolean owner;
        if (caller.getRole() == UserRoleType.ROLE_ADMIN) {
            CompanyAdmin admin = companyService.getOrCreateCompanyAdminForCurrentUser();
            owner = post.getCompanyAdminId().equals(admin.getId());
        } else {
            Employer callerEmployer = employerService.getEmployerByUserIdValidated(caller.getId());
            owner = post.getEmployerId().equals(callerEmployer.getId());
        }
        if (!owner) {
            throw new BusinessException(PostErrors.POST_OWNERSHIP_DENIED, post.getId());
        }
    }

    private List<PostSkill> persistPostSkills(Post post, PostDTO dto, JobTemplate template) {
        Map<Long, String> resolved = new LinkedHashMap<>();
        if (dto.getSkillIds() != null && !dto.getSkillIds().isEmpty()) {
            for (Skill s : catalogSkillService.getSkillsValidated(dto.getSkillIds())) {
                resolved.put(s.getId(), s.getTitle().getTitleEn());
            }
        } else if (template != null) {
            for (SkillVTO s : jobTemplateService.getJobTemplateSkills(template.getId())) {
                resolved.put(s.getId(), s.getTitle().getTitleEn());
            }
        }
        List<PostSkill> entities = resolved.entrySet().stream()
                .map(e -> PostSkill.builder().post(post).skillId(e.getKey()).skillName(e.getValue()).build())
                .toList();
        return postSkillRepository.replaceForPost(post.getId(), entities);
    }

    private List<PostQualification> persistPostQualifications(Post post, PostDTO dto, JobTemplate template) {
        Map<Long, String> resolved = new LinkedHashMap<>();
        if (dto.getQualificationIds() != null && !dto.getQualificationIds().isEmpty()) {
            for (Qualification q : catalogQualificationService.getQualificationsValidated(dto.getQualificationIds())) {
                resolved.put(q.getId(), q.getTitle().getTitleEn());
            }
        } else if (template != null) {
            for (QualificationVTO q : jobTemplateService.getJobTemplateQualifications(template.getId())) {
                resolved.put(q.getId(), q.getTitle().getTitleEn());
            }
        }
        List<PostQualification> entities = resolved.entrySet().stream()
                .map(e -> PostQualification.builder().post(post).qualificationId(e.getKey()).qualificationName(e.getValue()).build())
                .toList();
        return postQualificationRepository.replaceForPost(post.getId(), entities);
    }

    private List<PostVTO> assemblePostVTOs(List<Post> posts) {
        if (posts == null || posts.isEmpty()) {
            return Collections.emptyList();
        }
        List<Long> postIds = posts.stream().map(Post::getId).toList();
        Map<Long, PostField> fieldByPostId = postFieldRepository.selectByPostIds(postIds).stream()
                .collect(Collectors.toMap(pf -> pf.getPost().getId(), pf -> pf, (a, b) -> a));
        Map<Long, List<String>> skillsByPostId = postSkillRepository.selectByPostIds(postIds).stream()
                .collect(Collectors.groupingBy(ps -> ps.getPost().getId(),
                        Collectors.mapping(PostSkill::getSkillName, Collectors.toList())));
        Map<Long, List<String>> qualsByPostId = postQualificationRepository.selectByPostIds(postIds).stream()
                .collect(Collectors.groupingBy(pq -> pq.getPost().getId(),
                        Collectors.mapping(PostQualification::getQualificationName, Collectors.toList())));

        return posts.stream().map(post -> {
            CompanyAdmin admin = companyService.getCompanyAdminValidated(post.getCompanyAdminId());
            Employer employer = employerService.getEmployerValidated(post.getEmployerId());
            User empUser = userAccountService.getUserValidated(employer.getUserId());
            PostField pf = fieldByPostId.get(post.getId());
            String fieldName = null;
            Long fieldId = pf != null ? pf.getFieldId() : null;
            if (fieldId != null) {
                Field f = catalogFieldService.getFieldValidated(fieldId);
                fieldName = f.getTitle().getTitleEn();
            }
            Long templateId = pf != null ? pf.getJobTemplateId() : null;
            String templateName = null;
            if (templateId != null) {
                JobTemplate jt = jobTemplateService.getJobTemplateValidated(templateId);
                templateName = jt.getTitle().getTitleEn();
            }
            return postMapper.toPostVTO(
                    post,
                    admin.getCompanyName(),
                    empUser.getUserName(),
                    empUser.getEmail(),
                    pf != null ? pf.getCompanyFieldId() : null,
                    fieldId,
                    fieldName,
                    templateId,
                    templateName,
                    skillsByPostId.getOrDefault(post.getId(), Collections.emptyList()),
                    qualsByPostId.getOrDefault(post.getId(), Collections.emptyList())
            );
        }).toList();
    }

    private void publishPostPublishedEvent(Post post, List<String> skills, List<String> qualifications) {
        MQClientService mq = mqClientServiceProvider.getIfAvailable();
        if (mq == null) {
            log.debug("MQClientService not registered; skipping POST_PUBLISHED publication for postId={}", post.getId());
            return;
        }
        mq.sendTransactionalMessage(
                PostEvents.POST_PUBLISHED,
                PostPublishedEventData.builder()
                        .postId(post.getId())
                        .companyId(post.getCompanyAdminId())
                        .title(post.getTitle())
                        .skills(skills)
                        .qualifications(qualifications)
                        .build()
        );
    }

    private CreationFilter parseCreatedDateFilter(String createdDate) {
        if (createdDate == null || createdDate.isBlank()) {
            return null;
        }
        try {
            LocalDate parsed = LocalDate.parse(createdDate.trim());
            return CreationFilter.builder().createdOnFrom(parsed).createdOnTo(parsed).build();
        } catch (DateTimeParseException ex) {
            throw new BusinessException(ex, PostErrors.INVALID_SEARCH_DATE, createdDate);
        }
    }

    private PostOrderAttribute resolveOrderAttribute(String orderBy) {
        if (orderBy == null || orderBy.isBlank()) {
            return PostOrderAttribute.CREATED_ON;
        }
        try {
            return PostOrderAttribute.valueOf(orderBy.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return PostOrderAttribute.CREATED_ON;
        }
    }

    private String trimOrNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
