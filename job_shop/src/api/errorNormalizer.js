/**
 * Normalizes Axios HTTP / network / backend ErrorVTO responses into a uniform object.
 *
 * Backend ErrorVTO contract (`lib/common/_swagger/common.yaml`):
 * { code, messageEn, messageAr, reqBodyErrors: [{ field, message }] }
 */
export function normalizeApiError(error, lang = "EN") {
  if (!error) {
    return { status: 0, code: "UNKNOWN_ERROR", message: "An unexpected error occurred.", fieldErrors: {} };
  }

  const response = error.response;
  if (!response) {
    return {
      status: 0,
      code: "NETWORK_ERROR",
      message: error.message || "Unable to reach the JobShop server. Please check your connection.",
      fieldErrors: {},
    };
  }

  const data = response.data || {};
  const fieldErrors = {};
  if (Array.isArray(data.reqBodyErrors)) {
    data.reqBodyErrors.forEach((item) => {
      if (item && item.field) {
        fieldErrors[item.field] = item.message || "Invalid value";
      }
    });
  }

  const localizedMsg =
    lang === "AR"
      ? data.messageAr || data.messageEn
      : data.messageEn || data.messageAr;

  return {
    status: response.status,
    code: data.code || `HTTP_${response.status}`,
    message: localizedMsg || data.message || response.statusText || "Request failed.",
    fieldErrors,
  };
}
