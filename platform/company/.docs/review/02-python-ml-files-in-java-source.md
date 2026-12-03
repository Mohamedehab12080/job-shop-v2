# 02. [Resolved] Python ML scripts and model binaries inside `Employer/service/`

- **Severity:** High | **Confidence:** High
- **Targets:** Legacy `src/main/java/com/example/JOBSHOP/JOBSHOP/Employer/service/{modelTrainAndResponse.py,modelFinal.py,RandomClassifier.py,output.csv,output2.csv,jobs.csv,*.joblib}` and [`employerService.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Employer/service/employerService.java#L495)
- **Resolution:** Completed in Phase 1: moved datasets into [`ai-service/datasets/`](../../../../ai-service/datasets/), replaced legacy Flask scripts with standalone FastAPI microservice [`ai-service/`](../../../../ai-service/.docs/README.md) (`openapi.yaml`, `Dockerfile`, `7/7` passing `pytest` tests), and deleted all 9 `.py`/`.csv`/`.joblib` files from `Employer/service/`. Hardcoded CSV paths in legacy `employerService.java` will be retired with the legacy package in Phase 3/6 and replaced by `matching/adapter/ai-matching-adapter`.
