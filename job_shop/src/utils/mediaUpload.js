import { FILE_DOMAINS, fileApi } from "../api/fileApi";

/**
 * Temporary Phase 1 upload helper replacing legacy Cloudinary uploads until each screen is refactored.
 */
export async function uploadMediaFile(file, domainId = FILE_DOMAINS.GENERAL) {
  if (!file) throw new Error("No file selected for upload.");
  const res = await fileApi.uploadFile(domainId, file);
  const fid = res?.fid;
  return fid ? fileApi.getDownloadPath(fid) : "";
}
