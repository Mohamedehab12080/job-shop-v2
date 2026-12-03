import { FILE_DOMAINS } from "../utils/fileHelpers";
import { apiClient, cleanParams, getStoredLanguage, unwrap } from "./client";

export { FILE_DOMAINS };

function buildUploadFormData(file) {
  const formData = new FormData();
  formData.append("file", file);
  return formData;
}

/** OpenAPI contracts: `platform/file/_swagger/file-{file,file-version}.yaml` */
export const fileApi = {
  uploadFile: (domainId, file, language = getStoredLanguage()) =>
    unwrap(
      apiClient.post(`/api/v1/files/domains/${domainId}/upload`, buildUploadFormData(file), {
        params: cleanParams({ language }),
        headers: { "Content-Type": "multipart/form-data" },
      })
    ),

  uploadNewVersion: (fid, file) =>
    unwrap(
      apiClient.post(`/api/v1/files/${fid}/versions/upload`, buildUploadFormData(file), {
        headers: { "Content-Type": "multipart/form-data" },
      })
    ),

  getAllVersions: (fid) => unwrap(apiClient.get(`/api/v1/files/${fid}/versions`)),
  getFileMetadata: (fid) => unwrap(apiClient.get(`/api/v1/files/${fid}`)),
  deleteFile: (fid) => unwrap(apiClient.delete(`/api/v1/files/${fid}`)),

  fetchFileBlob: async (fid, language = getStoredLanguage()) => {
    const response = await apiClient.get(`/api/v1/files/${fid}/download`, {
      params: cleanParams({ language }),
      responseType: "blob",
    });
    return response.data;
  },

  triggerBrowserDownload: async (fid, fileName = "download") => {
    const blob = await fileApi.fetchFileBlob(fid);
    const url = window.URL.createObjectURL(blob);
    const link = document.createElement("a");
    link.href = url;
    link.download = fileName || `file-${fid}`;
    document.body.appendChild(link);
    link.click();
    link.remove();
    window.URL.revokeObjectURL(url);
  },

  getDownloadPath: (fid) => `/api/v1/files/${fid}/download`,
};
