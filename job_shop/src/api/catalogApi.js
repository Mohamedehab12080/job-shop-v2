import { apiClient, cleanParams, unwrap } from "./client";

/** OpenAPI contracts: `platform/catalog/_swagger/catalog-*.yaml` */
export const catalogApi = {
  getSkills: ({ query, page = 0, size = 100 } = {}) =>
    unwrap(apiClient.get("/api/v1/catalog/skills", { params: cleanParams({ query, page, size }) })),
  createSkill: (payload) => unwrap(apiClient.post("/api/v1/catalog/skills", payload)),
  getSkillById: (id) => unwrap(apiClient.get(`/api/v1/catalog/skills/${id}`)),

  getQualifications: ({ query, page = 0, size = 100 } = {}) =>
    unwrap(
      apiClient.get("/api/v1/catalog/qualifications", { params: cleanParams({ query, page, size }) })
    ),
  createQualification: (payload) =>
    unwrap(apiClient.post("/api/v1/catalog/qualifications", payload)),
  getQualificationById: (id) => unwrap(apiClient.get(`/api/v1/catalog/qualifications/${id}`)),

  getFields: ({ query, availableForCompany, page = 0, size = 100 } = {}) =>
    unwrap(
      apiClient.get("/api/v1/catalog/fields", {
        params: cleanParams({ query, availableForCompany, page, size }),
      })
    ),
  createField: (payload) => unwrap(apiClient.post("/api/v1/catalog/fields", payload)),
  getFieldById: (id) => unwrap(apiClient.get(`/api/v1/catalog/fields/${id}`)),

  getJobTemplates: ({ query, fieldId, companyScope, page = 0, size = 100 } = {}) =>
    unwrap(
      apiClient.get("/api/v1/catalog/job-templates", {
        params: cleanParams({ query, fieldId, companyScope, page, size }),
      })
    ),
  createJobTemplate: (payload) => unwrap(apiClient.post("/api/v1/catalog/job-templates", payload)),
  getJobTemplateById: (id) => unwrap(apiClient.get(`/api/v1/catalog/job-templates/${id}`)),
  getJobTemplateSkills: (id) => unwrap(apiClient.get(`/api/v1/catalog/job-templates/${id}/skills`)),
  getJobTemplateQualifications: (id) =>
    unwrap(apiClient.get(`/api/v1/catalog/job-templates/${id}/qualifications`)),
};
