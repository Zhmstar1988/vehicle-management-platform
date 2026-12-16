#!/bin/bash
# Local deployment script: build + docker-compose up
set -e
echo "=== Step 1: Maven build ==="
mvn clean package -B -ntp -DskipTests
echo "=== Step 2: Docker Compose up ==="
docker compose up -d --build
echo "=== Done. Gateway: http://localhost:8080 ==="