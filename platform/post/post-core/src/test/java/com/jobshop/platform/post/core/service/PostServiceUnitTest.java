package com.jobshop.platform.post.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.platform.catalog.api.service.FieldService;
import com.jobshop.platform.catalog.api.service.JobTemplateService;
import com.jobshop.platform.catalog.api.service.QualificationService;
import com.jobshop.platform.catalog.api.service.SkillService;
import com.jobshop.platform.company.api.service.CompanyFieldService;
import com.jobshop.platform.company.api.service.CompanyService;
import com.jobshop.platform.company.api.service.EmployerService;
import com.jobshop.platform.company.model.entity.Employer;
import com.jobshop.platform.post.api.repository.PostFieldRepository;
import com.jobshop.platform.post.api.repository.PostQualificationRepository;
import com.jobshop.platform.post.api.repository.PostRepository;
import com.jobshop.platform.post.api.repository.PostSkillRepository;
import com.jobshop.platform.post.core.mapper.PostMapper;
import com.jobshop.platform.post.model.entity.Post;
import com.jobshop.platform.post.model.enums.PostErrors;
import com.jobshop.platform.post.model.enums.PostEvents;
import com.jobshop.platform.post.model.event.data.PostDeletedEventData;
import com.jobshop.platform.post.model.generated.PostSearchRequest;
import com.jobshop.platform.post.model.generated.PostStatusVTO;
import com.jobshop.platform.user.api.service.UserAccountService;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.enums.UserRoleType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.ObjectProvider;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PostServiceUnitTest {

    @Mock private PostRepository postRepository;
    @Mock private PostFieldRepository postFieldRepository;
    @Mock private PostSkillRepository postSkillRepository;
    @Mock private PostQualificationRepository postQualificationRepository;
    @Mock private CompanyService companyService;
    @Mock private CompanyFieldService companyFieldService;
    @Mock private EmployerService employerService;
    @Mock private FieldService catalogFieldService;
    @Mock private JobTemplateService jobTemplateService;
    @Mock private SkillService catalogSkillService;
    @Mock private QualificationService catalogQualificationService;
    @Mock private UserAccountService userAccountService;
    @Mock private SyncedUserAdapterService syncedUserAdapterService;
    @Mock private ObjectProvider<MQClientService> mqProvider;
    @Mock private MQClientService mqClientService;
    @Mock private PostMapper postMapper;

    private PostServiceImpl postService;

    @BeforeEach
    void setUp() {
        lenient().when(mqProvider.getIfAvailable()).thenReturn(mqClientService);
        postService = new PostServiceImpl(
                postRepository, postFieldRepository, postSkillRepository, postQualificationRepository,
                companyService, companyFieldService, employerService, catalogFieldService,
                jobTemplateService, catalogSkillService, catalogQualificationService,
                userAccountService, syncedUserAdapterService, mqProvider, postMapper
        );
    }

    @Test
    void deletePostRejectsDifferentEmployerAndPublishesEventForOwner() {
        Post post = Post.builder().id(50L).companyAdminId(1L).companyProfileId(1L).employerId(11L).title("Java Dev").build();
        when(postRepository.selectById(50L)).thenReturn(Optional.of(post));
        when(syncedUserAdapterService.getCurrentUserId()).thenReturn(200L);
        when(userAccountService.getUserValidated(200L)).thenReturn(User.builder().id(200L).role(UserRoleType.ROLE_EMPLOYER).build());
        when(employerService.getEmployerByUserIdValidated(200L)).thenReturn(Employer.builder().id(99L).build());

        BusinessException ex = assertThrows(BusinessException.class, () -> postService.deletePost(50L));
        assertEquals(PostErrors.POST_OWNERSHIP_DENIED, ex.getError());

        when(employerService.getEmployerByUserIdValidated(200L)).thenReturn(Employer.builder().id(11L).build());
        when(postRepository.update(any(Post.class))).thenAnswer(inv -> inv.getArgument(0));

        PostStatusVTO status = postService.deletePost(50L);
        assertTrue(status.getStatus());

        ArgumentCaptor<PostDeletedEventData> captor = ArgumentCaptor.forClass(PostDeletedEventData.class);
        verify(mqClientService).sendTransactionalMessage(eq(PostEvents.POST_DELETED), captor.capture());
        assertEquals(50L, captor.getValue().getPostId());
    }

    @Test
    void searchPostsRejectsMalformedCreatedDateCleanly() {
        PostSearchRequest req = PostSearchRequest.builder().createdDate("03-12-2026").build();
        BusinessException ex = assertThrows(BusinessException.class, () -> postService.searchPosts(req));
        assertEquals(PostErrors.INVALID_SEARCH_DATE, ex.getError());
    }
}
