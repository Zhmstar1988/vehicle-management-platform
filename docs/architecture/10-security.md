# 安全设计

## JWT 认证 (jjwt 0.12.6)

- 算法: HMAC-SHA256
- 签发方: auth-service
- 验证方: Gateway JwtAuthFilter (order=-100)
- Payload: sub=userId, role, username, iat, exp
- 解析 API: Jwts.parser().verifyWith(key).build().parseSignedClaims(jwt)

## RBAC

- 管理员 (admin): 全部权限
- 员工 (employee): 车辆查询 + 业务单据 + 保养登记

## 风控规则

1. 登录 5 次失败 → 锁定 30 分钟
2. IP 限流: 登录 10/min, 其他 60/min
3. 敏感操作审计日志

## Istio mTLS

- STRICT 模式: 必须双向 TLS
- PERMISSIVE 模式 (staging): 允许明文