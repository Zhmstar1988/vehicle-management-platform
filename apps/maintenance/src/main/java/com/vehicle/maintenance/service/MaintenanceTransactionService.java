package com.vehicle.maintenance.service;

import com.vehicle.common.BizException;
import com.vehicle.common.Result;
import com.vehicle.maintenance.do.BaoYangDengJiDO;
import com.vehicle.maintenance.feign.VehicleClient;
import com.vehicle.maintenance.feign.LicenseClient;
import com.vehicle.maintenance.feign.NotificationClient;
import com.vehicle.maintenance.service.impl.BaoYangDengJiServiceImpl;
import io.seata.spring.annotation.GlobalTransactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Seata AT 分布式事务协调者服务
 * 事务链: maintenance → vehicle(check) → license(check) → notification → local INSERT
 * 所有参与服务都需要 seata-spring-boot-starter + undo_log 表 + data-source-proxy.enabled:true
 */
@Slf4j
@Service
public class MaintenanceTransactionService {

    @Autowired private VehicleClient vehicleClient;
    @Autowired private LicenseClient licenseClient;
    @Autowired private NotificationClient notificationClient;
    @Autowired private BaoYangDengJiServiceImpl baoYangService;

    /**
     * scheduleMaintenance — Seata AT 全局事务
     * name = "scheduleMaintenance" 会显示在 Seata Server 控制台
     * rollbackFor = Exception.class 确保任何异常触发回滚
     */
    @GlobalTransactional(
        name = "scheduleMaintenance",
        rollbackFor = Exception.class,
        timeoutMills = 30000
    )
    @Transactional
    public BaoYangDengJiDO scheduleMaintenance(BaoYangDengJiDO baoYang, Long vehicleId, Long licenseId) {
        log.info("[Seata AT] scheduleMaintenance start — xid in Seata Server");

        // Step 1: 远程调用 vehicle-service 校验车辆状态
        Result<Boolean> avail = vehicleClient.checkAvailability(vehicleId);
        if (avail.getCode() != 200 || !Boolean.TRUE.equals(avail.getData())) {
            log.warn("[Seata AT] FAIL Step 1 — 车辆不可用, 触发全局回滚");
            throw new BizException(5003, "车辆不可用，无法安排保养");
        }
        log.info("[Seata AT] Step 1 OK — 车辆可用");

        // Step 2: 远程调用 license-service 校验证件有效期
        Result<Boolean> valid = licenseClient.checkValidity(licenseId);
        if (valid.getCode() != 200 || !Boolean.TRUE.equals(valid.getData())) {
            log.warn("[Seata AT] FAIL Step 2 — 证件已过期, 触发全局回滚");
            throw new BizException(5004, "证件已过期，请先更新证件信息");
        }
        log.info("[Seata AT] Step 2 OK — 证件有效");

        // Step 3: 远程调用 notification-service 调度通知 (RocketMQ)
        try {
            notificationClient.scheduleNotification(
                "MAINTENANCE_REMINDER", 
                vehicleId, 
                baoYang.getGonghao(), 
                "车辆 " + baoYang.getChepaihao() + " 保养已安排"
            );
            log.info("[Seata AT] Step 3 OK — 通知已调度");
        } catch (Exception e) {
            log.warn("[Seata AT] Step 3 WARN — notification 调用失败，不阻塞主流程: {}", e.getMessage());
            // 注意: 这里如果通知失败但不触发回滚，因为 notification-service 
            // 不在 Seata 事务范围内 (RocketMQ 是最终一致性)
            // 实际生产应该用 RocketMQ 事务消息 + 本地消息表 outbox pattern
        }

        // Step 4: 本地插入 baoyangdengji (Seata 自动代理数据源写入 undo_log)
        baoYang.setAddtime(java.time.LocalDateTime.now());
        baoYangService.save(baoYang);
        log.info("[Seata AT] Step 4 OK — 保养单已保存 (undo_log 已由 Seata 自动写入)");

        log.info("[Seata AT] scheduleMaintenance SUCCESS — 全局提交");
        return baoYang;
    }
}
