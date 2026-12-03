import { normalizeApiError } from "../errorNormalizer";

describe("normalizeApiError", () => {
  test("extracts backend ErrorVTO localized message and reqBodyErrors map", () => {
    const axiosErr = {
      response: {
        status: 422,
        statusText: "Unprocessable Entity",
        data: {
          code: "APPLICATION-0002",
          messageEn: "Compatibility ratio 33% is below 50%.",
          messageAr: "نسبة التطابق أقل من الحد الأدنى",
          reqBodyErrors: [
            { field: "experience", message: "must be >= 0" },
            { field: "cvId", message: "invalid reference" },
          ],
        },
      },
    };

    const en = normalizeApiError(axiosErr, "EN");
    expect(en).toEqual({
      status: 422,
      code: "APPLICATION-0002",
      message: "Compatibility ratio 33% is below 50%.",
      fieldErrors: {
        experience: "must be >= 0",
        cvId: "invalid reference",
      },
    });

    const ar = normalizeApiError(axiosErr, "AR");
    expect(ar.message).toBe("نسبة التطابق أقل من الحد الأدنى");
  });

  test("handles network errors without response", () => {
    const res = normalizeApiError({ message: "Network Error" });
    expect(res.status).toBe(0);
    expect(res.code).toBe("NETWORK_ERROR");
    expect(res.message).toBe("Network Error");
  });
});
