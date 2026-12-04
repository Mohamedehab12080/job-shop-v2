import { ROLES, getDefaultHomePath, getRoleLabel, hasAnyRole, hasScope, normalizeRole } from "../rbac";

describe("rbac helpers", () => {
  test("normalizes legacy and canonical role strings", () => {
    expect(normalizeRole("admin")).toBe(ROLES.ADMIN);
    expect(normalizeRole("COMPANY")).toBe(ROLES.COMPANY_ADMIN);
    expect(normalizeRole("ROLE_EMPLOYER")).toBe(ROLES.EMPLOYER);
    expect(normalizeRole("job_seeker")).toBe(ROLES.JOB_SEEKER);
  });

  test("evaluates allowed roles and scopes accurately", () => {
    expect(hasAnyRole("COMPANY", [ROLES.COMPANY_ADMIN])).toBe(true);
    expect(hasAnyRole(ROLES.JOB_SEEKER, [ROLES.ADMIN, ROLES.EMPLOYER])).toBe(false);
    expect(hasScope(["240001", "260001"], "260001")).toBe(true);
    expect(hasScope(["240001"], "220001")).toBe(false);
  });

  test("resolves default landing paths and human labels", () => {
    expect(getDefaultHomePath(ROLES.ADMIN)).toBe("/company/dashboard");
    expect(getDefaultHomePath(ROLES.COMPANY_ADMIN)).toBe("/company/dashboard");
    expect(getDefaultHomePath(ROLES.EMPLOYER)).toBe("/employer/workspace");
    expect(getDefaultHomePath(ROLES.JOB_SEEKER)).toBe("/");
    expect(getRoleLabel(ROLES.ADMIN)).toBe("Company Admin");
    expect(getRoleLabel(ROLES.COMPANY_ADMIN)).toBe("Company Admin");
  });
});
