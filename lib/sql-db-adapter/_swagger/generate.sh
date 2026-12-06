#!/usr/bin/env bash
set -euo pipefail
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../../.." && pwd)"
MOD_DIR="$(cd "${SCRIPT_DIR}/.." && pwd)"
"${ROOT_DIR}/scripts/generate-swagger.sh" "${MOD_DIR}" "sql-db-adapter-model" "com.jobshop.lib.sql.db.adapter" "com/jobshop/lib/sql/db/adapter"
