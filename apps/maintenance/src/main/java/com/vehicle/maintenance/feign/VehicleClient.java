package com.vehicle.maintenance.feign;

import com.vehicle.common.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/**
 * Feign Client → vehicle-service
 * Seata AT 分支注册: 调用 vehicle-service 的数据库操作会被 Seata 代理
 */
@FeignClient(name = "vehicle-service", path = "/cheliangxinxi")
public interface VehicleClient {

    @GetMapping("/availability/{id}")
    Result<Boolean> checkAvailability(@PathVariable("id") Long vehicleId);

    @PostMapping("/{id}/status")
    Result<Void> updateStatus(@PathVariable("id") Long vehicleId, @RequestParam("status") String status);
}
