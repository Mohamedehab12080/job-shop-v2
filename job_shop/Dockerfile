FROM node:18-alpine AS builder
WORKDIR /app

COPY package.json package-lock.json ./
RUN npm ci --no-audit --no-fund

COPY public ./public
COPY src ./src
COPY tailwind.config.js ./tailwind.config.js

ARG REACT_APP_API_BASE_URL=http://localhost:8089
ENV REACT_APP_API_BASE_URL=${REACT_APP_API_BASE_URL}
ENV CI=true

RUN npm run build

FROM nginx:1.27-alpine AS runtime
COPY nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=builder /app/build /usr/share/nginx/html

EXPOSE 80

HEALTHCHECK --interval=15s --timeout=5s --retries=5 \
    CMD wget -qO- http://127.0.0.1:80/ > /dev/null || exit 1
