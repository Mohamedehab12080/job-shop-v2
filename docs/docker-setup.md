# Running JobShop with Docker Desktop

This stack runs the full platform — **MySQL 8**, **ActiveMQ Artemis**, **FastAPI Hybrid AI (`ai-service`)**, **Spring Boot 3.4.5 Backend (`jobshop-app`)**, and **React 18 SPA (`job_shop_front_end`)** — inside Docker Desktop via [`docker-compose.yml`](../docker-compose.yml).

## Prerequisites

- **Docker Desktop** running with the Linux containers / WSL 2 engine enabled.
- Optional: copy [`.env.docker.example`](../.env.docker.example) to `.env` if you need custom ports, SMTP credentials, or a custom `JWT_SECRET`.

## Start the Complete Stack

```bash
docker compose up -d --build
```

Check live container health:

```bash
docker compose ps
docker compose logs -f backend frontend ai-service
```

## Service URLs

| Service | Host URL | Purpose |
|---|---|---|
| **React Frontend (`job_shop_front_end`)** | http://localhost:3000 | Web application (Admin, Company, Employer, Seeker portals) |
| **Spring Boot REST API (`jobshop-app`)** | http://localhost:8089 | `/api/v1/**` REST endpoints |
| **Swagger UI** | http://localhost:8089/swagger-ui.html | Interactive OpenAPI documentation |
| **Backend Health** | http://localhost:8089/actuator/health | Spring Boot Actuator + DB + JMS readiness |
| **Hybrid AI Microservice** | http://localhost:5000/docs | FastAPI Swagger & ML endpoints (`/health`, `/v1/recommendations`) |
| **Artemis Console** | http://localhost:8161 | ActiveMQ Artemis broker console (`artemis` / `artemis`) |
| **MySQL 8 Database** | `localhost:3306` (`jobshop`) | Schema managed by Liquibase master changelog |

## Stop & Reset

```bash
# Stop containers while preserving DB, MQ, AI artifacts, and uploaded files:
docker compose down

# Stop containers AND wipe persistent volumes cleanly:
docker compose down -v
```
