#!/usr/bin/env bash
set -euo pipefail

# Config-driven OpenAPI / Swagger codegen launcher (see scripts/swagger-modules.json).
# Examples:
#   ./scripts/generate-swagger.sh service-user
#   ./scripts/generate-swagger.sh --all -o
#   ./scripts/generate-swagger.sh --list

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

if command -v python3 >/dev/null 2>&1; then
  exec python3 "${SCRIPT_DIR}/swagger_codegen.py" "$@"
elif command -v python >/dev/null 2>&1; then
  exec python "${SCRIPT_DIR}/swagger_codegen.py" "$@"
else
  echo "Python 3 is required to run scripts/swagger_codegen.py" >&2
  exit 1
fi
