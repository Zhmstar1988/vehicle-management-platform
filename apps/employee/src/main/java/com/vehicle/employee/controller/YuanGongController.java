package com.vehicle.employee.controller;

import com.vehicle.common.Result;
import com.vehicle.employee.do.YuanGongDO;
import com.vehicle.employee.service.YuanGongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * YuanGong Controller — 前缀: /yuangong
 */
@RestController
@RequestMapping("/yuangong")
public class YuanGongController {

    @Autowired
    private YuanGongService yuanGongService;

    @GetMapping("/list")
    public Result<List<YuanGongDO>> list() {
        return yuanGongService.listAll();
    }

    @GetMapping("/page")
    public Result<Map<String, Object>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return yuanGongService.page(page, size);
    }

    @GetMapping("/{id}")
    public Result<YuanGongDO> get(@PathVariable Long id) {
        return yuanGongService.getById(id);
    }

    @PostMapping
    public Result<YuanGongDO> create(@RequestBody YuanGongDO entity) {
        return yuanGongService.create(entity);
    }

    @PutMapping
    public Result<Void> update(@RequestBody YuanGongDO entity) {
        return yuanGongService.update(entity);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        return yuanGongService.delete(id);
    }
}
