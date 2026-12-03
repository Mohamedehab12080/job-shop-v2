/** Domain IDs seeded in `platform/file/_liquibase/changes/cs-2026-12-03-2.xml` */
export const FILE_DOMAINS = Object.freeze({
  USER_AVATAR: 2101,
  COMPANY_MEDIA: 2301,
  JOB_SEEKER_CV: 2403,
  POST_BANNER: 2501,
  APPLICATION_SNAPSHOT: 2601,
  GENERAL: 2901,
});

export const DOMAIN_RULES = Object.freeze({
  [FILE_DOMAINS.USER_AVATAR]: {
    maxBytes: 5 * 1024 * 1024,
    extensions: ["jpg", "jpeg", "png", "webp"],
    label: "Avatar image",
  },
  [FILE_DOMAINS.COMPANY_MEDIA]: {
    maxBytes: 10 * 1024 * 1024,
    extensions: ["jpg", "jpeg", "png", "webp", "pdf"],
    label: "Company media",
  },
  [FILE_DOMAINS.JOB_SEEKER_CV]: {
    maxBytes: 15 * 1024 * 1024,
    extensions: ["pdf", "doc", "docx"],
    label: "CV document",
  },
  [FILE_DOMAINS.POST_BANNER]: {
    maxBytes: 10 * 1024 * 1024,
    extensions: ["jpg", "jpeg", "png", "webp"],
    label: "Post banner",
  },
});

/** Validates a browser `File` against backend `fl_domain_config` size and extension limits. */
export function validateFileForDomain(file, domainId) {
  if (!file) return { valid: false, error: "No file selected." };
  const rules = DOMAIN_RULES[domainId];
  if (!rules) return { valid: true, error: null };

  const name = String(file.name || "");
  const ext = name.includes(".") ? name.split(".").pop().toLowerCase() : "";
  if (!rules.extensions.includes(ext)) {
    return {
      valid: false,
      error: `${rules.label} must be one of: ${rules.extensions.join(", ").toUpperCase()}.`,
    };
  }
  if (typeof file.size === "number" && file.size > rules.maxBytes) {
    const maxMb = Math.round(rules.maxBytes / (1024 * 1024));
    return {
      valid: false,
      error: `${rules.label} exceeds the ${maxMb} MB maximum size.`,
    };
  }
  return { valid: true, error: null };
}

/** Detects if an image/file reference is a backend FID or `/api/v1/files/{fid}/download` path. */
export function extractFileFid(value) {
  if (!value) return null;
  const raw = String(value).trim();
  const downloadMatch = raw.match(/\/api\/v1\/files\/([^/?#]+)\/download/i);
  if (downloadMatch) return downloadMatch[1];
  if (/^\d{10,}$/.test(raw)) return raw;
  return null;
}

export function formatFileSize(bytes) {
  if (!bytes || Number.isNaN(Number(bytes))) return "0 KB";
  const num = Number(bytes);
  if (num < 1024) return `${num} B`;
  if (num < 1024 * 1024) return `${(num / 1024).toFixed(1)} KB`;
  return `${(num / (1024 * 1024)).toFixed(2)} MB`;
}
