package com.vehicle.maintenance.controller;

import com.vehicle.common.Result;
import com.vehicle.maintenance.do.WeiXiuDengJiDO;
import com.vehicle.maintenance.service.WeiXiuDengJiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * WeiXiuDengJi Controller — 前缀: /weixiudengji
 */
@RestController
@RequestMapping("/weixiudengji")
public class WeiXiuDengJiController {

    @Autowired
    private WeiXiuDengJiService weiXiuDengJiService;

    @GetMapping("/list")
    public Result<List<WeiXiuDengJiDO>> list() {
        return weiXiuDengJiService.listAll();
    }

    @GetMapping("/page")
    public Result<Map<String, Object>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return weiXiuDengJiService.page(page, size);
    }

    @GetMapping("/{id}")
    public Result<WeiXiuDengJiDO> get(@PathVariable Long id) {
        return weiXiuDengJiService.getById(id);
    }

    @PostMapping
    public Result<WeiXiuDengJiDO> create(@RequestBody WeiXiuDengJiDO entity) {
        return weiXiuDengJiService.create(entity);
    }

    @PutMapping
    public Result<Void> update(@RequestBody WeiXiuDengJiDO entity) {
        return weiXiuDengJiService.update(entity);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        return weiXiuDengJiService.delete(id);
    }
}
