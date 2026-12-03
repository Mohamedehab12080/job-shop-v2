import { FILE_DOMAINS, extractFileFid, formatFileSize, validateFileForDomain } from "../fileHelpers";

describe("fileHelpers", () => {
  test("validates allowed extensions and size bounds per domain", () => {
    const validCv = { name: "resume.pdf", size: 2 * 1024 * 1024 };
    expect(validateFileForDomain(validCv, FILE_DOMAINS.JOB_SEEKER_CV)).toEqual({
      valid: true,
      error: null,
    });

    const badExtCv = { name: "virus.exe", size: 1024 };
    expect(validateFileForDomain(badExtCv, FILE_DOMAINS.JOB_SEEKER_CV).valid).toBe(false);

    const oversizedAvatar = { name: "avatar.png", size: 8 * 1024 * 1024 };
    expect(validateFileForDomain(oversizedAvatar, FILE_DOMAINS.USER_AVATAR).valid).toBe(false);
  });

  test("extracts backend file FID from raw FIDs and download paths", () => {
    expect(extractFileFid("24032612030001")).toBe("24032612030001");
    expect(extractFileFid("/api/v1/files/24032612030001/download")).toBe("24032612030001");
    expect(extractFileFid("https://cdn.example.com/pic.png")).toBeNull();
  });

  test("formats byte sizes cleanly", () => {
    expect(formatFileSize(512)).toBe("512 B");
    expect(formatFileSize(2048)).toBe("2.0 KB");
  });
});
