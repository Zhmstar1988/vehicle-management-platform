#!/bin/bash
# Helm install / upgrade vehicle platform
set -e
ENV="${1:-dev}"
echo "=== Helm install ($ENV) ==="
helm upgrade --install vehicle-platform deploy/helm/vehicle-platform \
    -f deploy/helm/vehicle-platform/values/$ENV.yaml \
    --namespace vehicle-platform --create-namespace
echo "=== Done ==="