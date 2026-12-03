import { apiClient, cleanParams, unwrap } from "./client";

/** OpenAPI contract: `platform/matching/_swagger/matching-endpoints.yaml` */
export const matchingApi = {
  getMatchedFeed: ({ page = 0, size = 20 } = {}) =>
    unwrap(apiClient.get("/api/v1/matching/feed", { params: cleanParams({ page, size }) })),
  recommendBySkills: ({ skills, topK = 10, threshold = 0.25 }) =>
    unwrap(apiClient.post("/api/v1/matching/recommendations", { skills, topK, threshold })),
  retrainAiModel: () => unwrap(apiClient.post("/api/v1/matching/ai/retrain")),
};
