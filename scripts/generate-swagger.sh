#!/usr/bin/env bash
set -euo pipefail

# Shared OpenAPI / Swagger codegen helper driven directly by Maven profiles.
# Usage: generate-swagger.sh <module-dir> <model-artifact-dir> <package-prefix> <package-relpath> [core-artifact-dir]

MOD_DIR="$1"
MODEL_DIR="$2"
PKG_PREFIX="$3"
PKG_REL="$4"
CORE_DIR="${5:-}"

echo "=== Generating Swagger models for ${PKG_PREFIX} ==="
mvn -f "${MOD_DIR}/${MODEL_DIR}/pom.xml" process-sources -Pservice-swagger-models "-Dswagger.package.path.prefix=${PKG_PREFIX}"

GEN_MODEL_OUT="${MOD_DIR}/${MODEL_DIR}/src/main/java/${PKG_REL}/model/generated"
rm -f "${GEN_MODEL_OUT}/ErrorVTO.java" "${GEN_MODEL_OUT}/AppLanguages.java"

if [[ "${MODEL_DIR}" != "common-model" ]]; then
  for file in TitleTO.java DescriptionTO.java NewRecordVTO.java LookupVTO.java LightLookupVTO.java LookupDTO.java LookupResultSet.java RecordAttributeVTO.java; do
    rm -f "${GEN_MODEL_OUT}/${file}"
  done
fi
if [[ "${MODEL_DIR}" != "user-adapter-model" ]]; then
  for file in CreationVTO.java ModificationVTO.java LightUserVTO.java LightUserResultSet.java Genders.java; do
    rm -f "${GEN_MODEL_OUT}/${file}"
  done
fi
if [[ "${MODEL_DIR}" != "sql-db-adapter-model" ]]; then
  rm -f "${GEN_MODEL_OUT}/OrderDirections.java"
fi
if [[ "${MODEL_DIR}" != "notification-model" ]]; then
  rm -f "${GEN_MODEL_OUT}/NotificationType.java"
fi

if [[ -n "${CORE_DIR}" ]]; then
  echo "=== Generating Swagger controllers for ${PKG_PREFIX} ==="
  mvn -f "${MOD_DIR}/${CORE_DIR}/pom.xml" process-sources -Pservice-swagger-controllers "-Dswagger.package.path.prefix=${PKG_PREFIX}"
fi
