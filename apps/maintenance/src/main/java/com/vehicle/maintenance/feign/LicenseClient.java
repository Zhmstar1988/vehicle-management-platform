package com.vehicle.maintenance.feign;

import com.vehicle.common.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "license-service", path = "/zhengjianxinxi")
public interface LicenseClient {

    @GetMapping("/validity/{id}")
    Result<Boolean> checkValidity(@PathVariable("id") Long licenseId);

    @GetMapping("/gonghao/{gonghao}")
    Result<com.vehicle.license.do.ZhengJianXinXiDO> getByGonghao(@PathVariable("gonghao") String gonghao);
}
