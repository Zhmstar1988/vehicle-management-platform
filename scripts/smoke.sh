#!/bin/bash
# Smoke test for deployed services
GATEWAY="${1:-http://localhost:8080}"
echo "=== Smoke Test ==="
echo "1. Gateway health:"
curl -sf "$GATEWAY/actuator/health" && echo "OK" || echo "FAIL"
echo "2. Auth login:"
curl -sf -X POST "$GATEWAY/api/auth/login" -H "Content-Type: application/json" -d '{"username":"admin","password":"admin"}' && echo "" || echo "FAIL"
echo "3. Vehicle list:"
curl -sf "$GATEWAY/api/vehicle/cheliangxinxi/list" -H "Authorization: Bearer test" || echo "(expected 401 without token)"
echo "=== Done ==="