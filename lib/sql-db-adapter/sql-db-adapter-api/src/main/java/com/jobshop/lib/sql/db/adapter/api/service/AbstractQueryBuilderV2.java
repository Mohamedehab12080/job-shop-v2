package com.jobshop.lib.sql.db.adapter.api.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lombok.AllArgsConstructor;
import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.session.model.enums.CommonRequestContextKeys;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.dto.SortingInfo;
import com.jobshop.lib.sql.db.adapter.model.entity.Activation;
import com.jobshop.lib.sql.db.adapter.model.entity.Activation_;
import com.jobshop.lib.sql.db.adapter.model.entity.SoftDeletion;
import com.jobshop.lib.sql.db.adapter.model.entity.SoftDeletion_;
import com.jobshop.lib.sql.db.adapter.model.entity.Title;
import com.jobshop.lib.sql.db.adapter.model.entity.Title_;
import com.jobshop.lib.sql.db.adapter.model.filter.CreationFilter;
import com.jobshop.lib.sql.db.adapter.model.filter.ModificationFilter;
import com.jobshop.lib.sql.db.adapter.model.filter.TitleFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.ActivationFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.CreationFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.ModificationFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import com.jobshop.lib.sql.db.adapter.model.interfaces.SoftDeletionFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.TitleFiltered;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit_;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit_;
import com.jobshop.lib.user.adapter.model.entity.SyncedUser_;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static com.jobshop.lib.sql.db.adapter.model.enums.SQLDatabaseAdapterErrors.UN_SUPPORTED_ORDER_BY_ATTR;

@AllArgsConstructor
public abstract class AbstractQueryBuilderV2<ENTITY, FILTER extends SearchFilter<? extends OrderAttributes>> {
    // The alias of the queried entity in every query of the builder
    protected static final String ITEM_ALIAS = "item";

    private final EntityManager em;
    private final RequestContext context;
    private final Class<ENTITY> ENTITY_CLASS_TYPE;
    private final Class<FILTER> FILTER_CLASS_TYPE;

    @SuppressWarnings("unchecked")
    public AbstractQueryBuilderV2(EntityManager em, RequestContext context) {
        this.em = em;
        this.context = context;
        this.ENTITY_CLASS_TYPE = (Class<ENTITY>) ((java.lang.reflect.ParameterizedType) this.getClass()
                .getGenericSuperclass()).getActualTypeArguments()[0];
        this.FILTER_CLASS_TYPE = (Class<FILTER>) ((java.lang.reflect.ParameterizedType) this.getClass()
                .getGenericSuperclass()).getActualTypeArguments()[1];
    }

    public AbstractQueryBuilderV2(EntityManager em) {
        this(em, null);
    }

    public List<ENTITY> selectAllByFilters(FILTER filters) {
        String hql = "SELECT " + (isDistinct() ? "DISTINCT " : " ") + "item " +
                "FROM " + ENTITY_CLASS_TYPE.getCanonicalName() + " item "
                + this.joinQuery(filters);

        List<QBCondition> conditions = this.evaluateWhereConditions(filters);
        List<QBCondition> onConditions = this.evaluateOnConditions(filters);

        if (!conditions.isEmpty())
            hql += this.constructWhereCondition(conditions);

        hql += this.constructOrderStatement(filters);

        TypedQuery<ENTITY> query = em.createQuery(hql, ENTITY_CLASS_TYPE);

        List<QBCondition> allConditions = new ArrayList<>(conditions);
        if (onConditions != null) {
            allConditions.addAll(onConditions);
        }
        this.setParameters(query, allConditions);

        PaginationInfo pagination = filters.getPagination();
        if (pagination != null && pagination.isValidPagination() && !pagination.getNoPagination()) {
            query.setFirstResult(pagination.getPageNum() * pagination.getPageSize());
            query.setMaxResults(pagination.getPageSize());
        }
        return query.getResultList();
    }

    public Long countAllByFilters(FILTER filters) {
        String hql = "SELECT COUNT(" + (isDistinct() ? "DISTINCT " : " ") + "item) " +
                "FROM " + ENTITY_CLASS_TYPE.getCanonicalName() + " item "
                + this.joinQuery(filters).replaceAll("(?i)FETCH", ""); // Remove FETCH keyword from join for count query

        List<QBCondition> conditions = this.evaluateWhereConditions(filters);
        List<QBCondition> onConditions = this.evaluateOnConditions(filters);

        if (!conditions.isEmpty())
            hql += this.constructWhereCondition(conditions);

        TypedQuery<Long> query = em.createQuery(hql, Long.class);

        List<QBCondition> allConditions = new ArrayList<>(conditions);
        if (onConditions != null) {
            allConditions.addAll(onConditions);
        }
        this.setParameters(query, allConditions);

        return query.getSingleResult();
    }

    protected String constructWhereCondition(List<QBCondition> conditions) {
        StringBuilder whereClause = new StringBuilder(" WHERE ");
        for (int i = 0; i < conditions.size(); i++) {
            String condition = conditions.get(i).getCondition().replaceAll(":PH", ":" + conditions.get(i).getPlaceHolder());
            whereClause.append(condition);
            if (i < conditions.size() - 1) {
                whereClause.append(" AND ");
            }
        }
        return whereClause.toString();
    }

    protected String constructOrderStatement(SortingInfo<? extends OrderAttributes> sortingInfo) {
        try {
            OrderAttributes orderBy = sortingInfo.getOrderAttribute(this.FILTER_CLASS_TYPE);
            String orderByStr = orderBy.attributeName();

            if (orderBy.isLocalized()) {
                AppLanguages lang = context != null
                        ? context.get(CommonRequestContextKeys.REQUEST_LANGUAGE, AppLanguages.class)
                        : null;
                if (lang == null) {
                    lang = AppLanguages.defaultLanguage();
                }
                orderByStr += lang.attributePostfix();
            }
            return " ORDER BY " + orderByStr + " " + sortingInfo.getDir();
        } catch (IllegalArgumentException ex) {
            throw new BusinessException(ex, UN_SUPPORTED_ORDER_BY_ATTR, sortingInfo.getBy());
        }
    }

    protected String constructOrderStatement(FILTER filters) {
        if (filters.getSorting() != null && filters.getSorting().getIsApplied())
            return this.constructOrderStatement(filters.getSorting());
        else if (filters.getDefaultSorting() != null && filters.getDefaultSorting().getIsApplied())
            return this.constructOrderStatement(filters.getDefaultSorting());
        else
            return "";
    }

    public String joinQuery(FILTER filters) {
        return "";
    }

    public Boolean isDistinct() {
        return false;
    }

    // Builds "item.a.b" from the generated metamodel names, e.g. path(WFTimer_.DOMAIN, SCDomain_.ID)
    protected static String path(String... attributes) {
        return aliasPath(ITEM_ALIAS, attributes);
    }

    protected static String aliasPath(String alias, String... attributes) {
        return alias + "." + String.join(".", attributes);
    }

    // Shared-column filters, for an entity that embeds Title, CreationAudit, ModificationAudit, Activation and
    // SoftDeletion under their ATTRIBUTE_NAME. The title values are trimmed; blank ones are skipped. Each filter has an
    // alias form for the same embeddables on a joined entity, e.g. addCreationFilters(PRODUCT, conditions, filters);
    // its placeholders are prefixed with the alias, so the item and a joined entity can be filtered in one query.
    protected void addTitleFilters(List<QBCondition> conditions, TitleFiltered filters) {
        addTitleFilters(ITEM_ALIAS, conditions, filters);
    }

    protected void addTitleFilters(String alias, List<QBCondition> conditions, TitleFiltered filters) {
        TitleFilter title = filters == null ? null : filters.getTitleFilter();
        if (title == null)
            return;

        if (title.getTitleEn() != null && !title.getTitleEn().trim().isEmpty())
            conditions.add(QBCondition.builder().placeHolder(placeHolder(alias, "titleEn")).value(title.getTitleEn().trim())
                    .condition("LOWER(" + aliasPath(alias, Title.ATTRIBUTE_NAME, Title_.TITLE_EN) + ") = LOWER(:PH)").build());

        if (title.getTitleAr() != null && !title.getTitleAr().trim().isEmpty())
            conditions.add(QBCondition.builder().placeHolder(placeHolder(alias, "titleAr")).value(title.getTitleAr().trim())
                    .condition("LOWER(" + aliasPath(alias, Title.ATTRIBUTE_NAME, Title_.TITLE_AR) + ") = LOWER(:PH)").build());

        if (title.getTitleSearch() != null && !title.getTitleSearch().trim().isEmpty())
            conditions.add(QBCondition.builder().placeHolder(placeHolder(alias, "titleSearch"))
                    .value("%" + title.getTitleSearch().trim() + "%")
                    .condition("(LOWER(" + aliasPath(alias, Title.ATTRIBUTE_NAME, Title_.TITLE_EN) + ") LIKE LOWER(:PH) OR LOWER("
                            + aliasPath(alias, Title.ATTRIBUTE_NAME, Title_.TITLE_AR) + ") LIKE LOWER(:PH))").build());
    }

    protected void addCreationFilters(List<QBCondition> conditions, CreationFiltered filters) {
        addCreationFilters(ITEM_ALIAS, conditions, filters);
    }

    protected void addCreationFilters(String alias, List<QBCondition> conditions, CreationFiltered filters) {
        CreationFilter creation = filters == null ? null : filters.getCreationFilter();
        if (creation == null)
            return;

        if (creation.getCreatedOnFrom() != null)
            conditions.add(QBCondition.builder().placeHolder(placeHolder(alias, "createdOnFrom")).value(creation.getCreatedOnFrom().atStartOfDay())
                    .condition(aliasPath(alias, CreationAudit.ATTRIBUTE_NAME, CreationAudit_.CREATED_ON) + " >= :PH").build());

        if (creation.getCreatedOnTo() != null)
            conditions.add(QBCondition.builder().placeHolder(placeHolder(alias, "createdOnTo")).value(creation.getCreatedOnTo().atTime(LocalTime.MAX))
                    .condition(aliasPath(alias, CreationAudit.ATTRIBUTE_NAME, CreationAudit_.CREATED_ON) + " <= :PH").build());

        if (creation.getCreatedById() != null)
            conditions.add(QBCondition.builder().placeHolder(placeHolder(alias, "createdById")).value(creation.getCreatedById())
                    .condition(aliasPath(alias, CreationAudit.ATTRIBUTE_NAME, CreationAudit_.CREATED_BY, SyncedUser_.ID) + " = :PH").build());
    }

    protected void addModificationFilters(List<QBCondition> conditions, ModificationFiltered filters) {
        addModificationFilters(ITEM_ALIAS, conditions, filters);
    }

    protected void addModificationFilters(String alias, List<QBCondition> conditions, ModificationFiltered filters) {
        ModificationFilter modification = filters == null ? null : filters.getModificationFilter();
        if (modification == null)
            return;

        if (modification.getLastModifiedOnFrom() != null)
            conditions.add(QBCondition.builder().placeHolder(placeHolder(alias, "lastModifiedOnFrom")).value(modification.getLastModifiedOnFrom().atStartOfDay())
                    .condition(aliasPath(alias, ModificationAudit.ATTRIBUTE_NAME, ModificationAudit_.LAST_MODIFIED_ON) + " >= :PH").build());

        if (modification.getLastModifiedOnTo() != null)
            conditions.add(QBCondition.builder().placeHolder(placeHolder(alias, "lastModifiedOnTo")).value(modification.getLastModifiedOnTo().atTime(LocalTime.MAX))
                    .condition(aliasPath(alias, ModificationAudit.ATTRIBUTE_NAME, ModificationAudit_.LAST_MODIFIED_ON) + " <= :PH").build());

        if (modification.getLastModifiedById() != null)
            conditions.add(QBCondition.builder().placeHolder(placeHolder(alias, "lastModifiedById")).value(modification.getLastModifiedById())
                    .condition(aliasPath(alias, ModificationAudit.ATTRIBUTE_NAME, ModificationAudit_.LAST_MODIFIED_BY, SyncedUser_.ID) + " = :PH").build());
    }

    protected void addActivationFilters(List<QBCondition> conditions, ActivationFiltered filters) {
        addActivationFilters(ITEM_ALIAS, conditions, filters);
    }

    protected void addActivationFilters(String alias, List<QBCondition> conditions, ActivationFiltered filters) {
        Boolean isActive = filters == null ? null : filters.getIsActive();
        if (isActive != null)
            conditions.add(QBCondition.builder().placeHolder(placeHolder(alias, "isActive")).value(isActive)
                    .condition(aliasPath(alias, Activation.ATTRIBUTE_NAME, Activation_.IS_ACTIVE) + " = :PH").build());
    }

    protected void addSoftDeletionFilters(List<QBCondition> conditions, SoftDeletionFiltered filters) {
        addSoftDeletionFilters(ITEM_ALIAS, conditions, filters);
    }

    protected void addSoftDeletionFilters(String alias, List<QBCondition> conditions, SoftDeletionFiltered filters) {
        Boolean isDeleted = filters == null ? null : filters.getIsDeleted();
        if (isDeleted != null)
            conditions.add(QBCondition.builder().placeHolder(placeHolder(alias, "isDeleted")).value(isDeleted)
                    .condition(aliasPath(alias, SoftDeletion.ATTRIBUTE_NAME, SoftDeletion_.IS_DELETED) + " = :PH").build());
    }

    // The placeholder of a shared-column filter: its name on the item, prefixed with the alias on a joined entity
    private static String placeHolder(String alias, String name) {
        return ITEM_ALIAS.equals(alias) ? name : alias + Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    public abstract List<QBCondition> evaluateWhereConditions(FILTER filters);
    public List<QBCondition> evaluateOnConditions(FILTER filters){return List.of();};

    public void setParameters(TypedQuery<?> query, List<QBCondition> conditions) {
        for (QBCondition condition : conditions) {
            query.setParameter(condition.getPlaceHolder(), condition.getValue());
        }
    }
}
