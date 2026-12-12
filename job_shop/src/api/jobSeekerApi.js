import { apiClient, unwrap } from "./client";

/** OpenAPI contracts: `platform/job-seeker/_swagger/job-seeker-*.yaml` */
export const jobSeekerApi = {
  getMyProfile: () => unwrap(apiClient.get("/api/v1/job-seekers/me")),
  updateMyProfile: (payload) => unwrap(apiClient.put("/api/v1/job-seekers/me", payload)),
  updateMyPicture: (picture) =>
    unwrap(apiClient.put("/api/v1/job-seekers/me/picture", { picture })),
  getProfileById: (jobSeekerId) =>
    unwrap(apiClient.get(`/api/v1/job-seekers/${jobSeekerId}/profile`)),

  saveMySkillsAndQualifications: (payload) =>
    unwrap(apiClient.put("/api/v1/job-seekers/me/skills-qualifications", payload)),
  getMySkillsAndQualifications: () =>
    unwrap(apiClient.get("/api/v1/job-seekers/me/skills-qualifications")),
  getSkillsAndQualifications: (jobSeekerId) =>
    unwrap(apiClient.get(`/api/v1/job-seekers/${jobSeekerId}/skills-qualifications`)),
  deleteMySkill: (skillId) =>
    unwrap(apiClient.delete(`/api/v1/job-seekers/me/skills/${skillId}`)),
  deleteMyQualification: (qualificationId) =>
    unwrap(apiClient.delete(`/api/v1/job-seekers/me/qualifications/${qualificationId}`)),

  uploadMyCv: (payload) => unwrap(apiClient.post("/api/v1/job-seekers/me/cvs", payload)),
  analyzeMyCv: (cvId) => unwrap(apiClient.post(`/api/v1/job-seekers/me/cvs/${cvId}/analyze`)),
  getJobSeekerCvs: (jobSeekerId) =>
    unwrap(apiClient.get(`/api/v1/job-seekers/${jobSeekerId}/cvs`)),
  deleteMyCv: (cvId) => unwrap(apiClient.delete(`/api/v1/job-seekers/me/cvs/${cvId}`)),
};
