# syntax=docker/dockerfile:1.7

FROM maven:3.9.9-eclipse-temurin-17 AS builder
WORKDIR /workspace

COPY pom.xml ./pom.xml
COPY lib ./lib
COPY platform ./platform
COPY jobshop ./jobshop

RUN --mount=type=cache,target=/root/.m2 \
    mvn -B -pl jobshop/jobshop-app -am -DskipTests package

FROM eclipse-temurin:17-jre-jammy AS runtime
WORKDIR /app

RUN apt-get update \
    && apt-get install -y --no-install-recommends curl \
    && rm -rf /var/lib/apt/lists/* \
    && mkdir -p /app/storage/files /app/jobshop/config

COPY --from=builder /workspace/jobshop/config ./jobshop/config
COPY --from=builder /workspace/jobshop/jobshop-app/target/jobshop-app-0.0.1-SNAPSHOT.jar ./app.jar

EXPOSE 8089

HEALTHCHECK --interval=20s --timeout=5s --start-period=60s --retries=6 \
    CMD curl -fsS http://localhost:8089/actuator/health || exit 1

ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "-jar", "/app/app.jar"]
