import { apiClient, unwrap } from "./client";

/** OpenAPI contracts: `platform/company/_swagger/company-*.yaml` */
export const companyApi = {
  getMyCompany: () => unwrap(apiClient.get("/api/v1/companies/me")),
  updateMyCompany: (payload) => unwrap(apiClient.put("/api/v1/companies/me", payload)),
  getCompanyProfile: (companyId) =>
    unwrap(apiClient.get(`/api/v1/companies/${companyId}/profile`)),

  createCompanyField: (payload) => unwrap(apiClient.post("/api/v1/companies/me/fields", payload)),
  getCompanyFields: (companyId) =>
    unwrap(apiClient.get(`/api/v1/companies/${companyId}/fields`)),
  updateCompanyField: (fieldId, payload) =>
    unwrap(apiClient.put(`/api/v1/company-fields/${fieldId}`, payload)),
  deleteCompanyField: (fieldId) =>
    unwrap(apiClient.delete(`/api/v1/company-fields/${fieldId}`)),
  getCompanyFieldJobs: (fieldId) =>
    unwrap(apiClient.get(`/api/v1/company-fields/${fieldId}/jobs`)),

  provisionEmployer: (payload) =>
    unwrap(apiClient.post("/api/v1/companies/me/employers", payload)),
  getCompanyEmployers: (companyId) =>
    unwrap(apiClient.get(`/api/v1/companies/${companyId}/employers`)),
  deleteEmployer: (employerId) =>
    unwrap(apiClient.delete(`/api/v1/companies/me/employers/${employerId}`)),
  assignEmployerFields: (employerId, companyFieldIds) =>
    unwrap(apiClient.post(`/api/v1/employers/${employerId}/fields`, { companyFieldIds })),
  getEmployerFields: (employerId) =>
    unwrap(apiClient.get(`/api/v1/employers/${employerId}/fields`)),
  getEmployerById: (employerId) => unwrap(apiClient.get(`/api/v1/employers/${employerId}`)),
  getEmployerProfile: (employerId) =>
    unwrap(apiClient.get(`/api/v1/employers/${employerId}/profile`)),
  getMyEmployerProfile: () => unwrap(apiClient.get("/api/v1/employers/me")),
  updateMyEmployerProfile: (payload) =>
    unwrap(apiClient.put("/api/v1/employers/me", payload)),
};
