#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

read -rp "MySQL username [root]: " input_user
export DB_USERNAME="${input_user:-root}"

read -rsp "MySQL password: " input_pass
echo
export DB_PASSWORD="$input_pass"

export DB_URL="${DB_URL:-jdbc:mysql://localhost:3306/retail_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC}"

echo "Starting Retail Backend on http://localhost:8081 ..."
./mvnw spring-boot:run