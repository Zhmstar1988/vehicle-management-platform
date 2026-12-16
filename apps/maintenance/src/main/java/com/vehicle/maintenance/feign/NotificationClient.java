package com.vehicle.maintenance.feign;

import com.vehicle.common.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "notification-service", path = "/notification")
public interface NotificationClient {

    @PostMapping("/schedule")
    Result<Void> scheduleNotification(@RequestParam("type") String type, 
                                       @RequestParam("targetId") Long targetId,
                                       @RequestParam("gonghao") String gonghao,
                                       @RequestParam("content") String content);
}
