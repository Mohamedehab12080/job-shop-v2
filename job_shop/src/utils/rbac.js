export const ROLES = Object.freeze({
  ADMIN: "ROLE_ADMIN",
  COMPANY_ADMIN: "ROLE_COMPANY_ADMIN",
  EMPLOYER: "ROLE_EMPLOYER",
  JOB_SEEKER: "ROLE_JOB_SEEKER",
});

const ROLE_ALIASES = {
  ADMIN: ROLES.ADMIN,
  ROLE_ADMIN: ROLES.ADMIN,
  COMPANY: ROLES.COMPANY_ADMIN,
  COMPANY_ADMIN: ROLES.COMPANY_ADMIN,
  ROLE_COMPANY_ADMIN: ROLES.COMPANY_ADMIN,
  EMPLOYER: ROLES.EMPLOYER,
  ROLE_EMPLOYER: ROLES.EMPLOYER,
  JOB_SEEKER: ROLES.JOB_SEEKER,
  JOBSEEKER: ROLES.JOB_SEEKER,
  ROLE_JOB_SEEKER: ROLES.JOB_SEEKER,
};

/** Maps raw backend/JWT role strings to canonical `ROLE_*` names. */
export function normalizeRole(rawRole) {
  if (!rawRole) return "";
  const upper = String(rawRole).trim().toUpperCase();
  return ROLE_ALIASES[upper] || upper;
}

export function getRoleLabel(rawRole) {
  switch (normalizeRole(rawRole)) {
    case ROLES.ADMIN:
    case ROLES.COMPANY_ADMIN:
      return "Company Admin";
    case ROLES.EMPLOYER:
      return "Employer";
    case ROLES.JOB_SEEKER:
      return "Job Seeker";
    default:
      return "Member";
  }
}

export function isAdminRole(rawRole) {
  const canonical = normalizeRole(rawRole);
  return canonical === ROLES.ADMIN || canonical === ROLES.COMPANY_ADMIN;
}

export function hasAnyRole(userRole, allowedRoles = []) {
  if (!allowedRoles || allowedRoles.length === 0) return true;
  const canonical = normalizeRole(userRole);
  const normalizedAllowed = allowedRoles.map(normalizeRole);
  if (
    canonical === ROLES.ADMIN &&
    normalizedAllowed.includes(ROLES.COMPANY_ADMIN)
  ) {
    return true;
  }
  return normalizedAllowed.includes(canonical);
}

export function hasScope(scopes = [], requiredScope) {
  if (!requiredScope) return true;
  if (!Array.isArray(scopes)) return false;
  return scopes.includes(requiredScope);
}

export function getDefaultHomePath(role) {
  switch (normalizeRole(role)) {
    case ROLES.ADMIN:
    case ROLES.COMPANY_ADMIN:
      return "/company/dashboard";
    case ROLES.EMPLOYER:
      return "/employer/workspace";
    default:
      return "/";
  }
}
