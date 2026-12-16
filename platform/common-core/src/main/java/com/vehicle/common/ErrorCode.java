package com.vehicle.common;

import lombok.Getter;

@Getter
public enum ErrorCode {
    // 2xx success
    SUCCESS(200, "success"),
    // 4xx client
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未认证"),
    FORBIDDEN(403, "无权限"),
    NOT_FOUND(404, "资源不存在"),
    TOO_MANY_REQUESTS(429, "请求过于频繁"),
    // 5xx server
    SERVER_ERROR(500, "服务器内部错误"),
    SERVICE_UNAVAILABLE(503, "服务不可用"),
    // Auth 1xxx
    TOKEN_EXPIRED(1001, "Token已过期"),
    TOKEN_INVALID(1002, "Token无效"),
    LOGIN_FAIL(1003, "登录失败"),
    ACCOUNT_LOCKED(1004, "账号已锁定"),
    // Employee 2xxx
    EMPLOYEE_NOT_FOUND(2001, "员工不存在"),
    EMPLOYEE_GONGHAO_DUP(2002, "工号已存在"),
    // Vehicle 3xxx
    VEHICLE_NOT_FOUND(3001, "车辆不存在"),
    VEHICLE_PLATE_DUP(3002, "车牌号已存在"),
    VEHICLE_NOT_AVAILABLE(3003, "车辆不可用"),
    VEHICLE_STATUS_INVALID(3004, "车辆状态异常"),
    // License 4xxx
    LICENSE_NOT_FOUND(4001, "证件不存在"),
    LICENSE_EXPIRED(4002, "证件已过期"),
    LICENSE_SOON_EXPIRE(4003, "证件即将过期"),
    // Maintenance 5xxx
    MAINT_NOT_FOUND(5001, "保养记录不存在"),
    MAINT_BIANHAO_DUP(5002, "保养编号重复"),
    MAINT_VEHICLE_INVALID(5003, "保养车辆校验失败"),
    MAINT_LICENSE_INVALID(5004, "保养证件校验失败"),
    // Accident 6xxx
    ACCIDENT_NOT_FOUND(6001, "事故记录不存在"),
    // Violation 7xxx
    VIOLATION_NOT_FOUND(7001, "违章记录不存在"),
    // Fuel 8xxx
    FUEL_NOT_FOUND(8001, "加油记录不存在"),
    FUEL_BIANHAO_DUP(8002, "加油编号重复"),
    // Business 9xxx
    BIZ_CHECK_FAIL(9001, "业务校验失败"),
    DATA_NOT_FOUND(9002, "数据不存在"),
    DATA_DUPLICATE(9003, "数据重复"),
    PARAM_INVALID(9004, "参数不合法");

    private final int code;
    private final String msg;

    ErrorCode(int code, String msg) { this.code = code; this.msg = msg; }
}
