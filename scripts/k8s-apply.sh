#!/bin/bash
# Apply K8s manifests
set -e
ENV="${1:-dev}"
echo "=== Applying K8s manifests ($ENV) ==="
kubectl apply -f deploy/k8s/base/
kubectl apply -k deploy/k8s/overlays/$ENV/
echo "=== Waiting for rollout ==="
for svc in gateway auth employee vehicle license maintenance; do
    kubectl rollout status deploy/$svc-service -n vehicle-platform --timeout=300s || true
done
echo "=== Done ==="