package com.vehicle.accident.controller;

import com.vehicle.common.Result;
import com.vehicle.accident.do.ShiGuDengJiDO;
import com.vehicle.accident.service.ShiGuDengJiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * ShiGuDengJi Controller — 前缀: /shigudengji
 */
@RestController
@RequestMapping("/shigudengji")
public class ShiGuDengJiController {

    @Autowired
    private ShiGuDengJiService shiGuDengJiService;

    @GetMapping("/list")
    public Result<List<ShiGuDengJiDO>> list() {
        return shiGuDengJiService.listAll();
    }

    @GetMapping("/page")
    public Result<Map<String, Object>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return shiGuDengJiService.page(page, size);
    }

    @GetMapping("/{id}")
    public Result<ShiGuDengJiDO> get(@PathVariable Long id) {
        return shiGuDengJiService.getById(id);
    }

    @PostMapping
    public Result<ShiGuDengJiDO> create(@RequestBody ShiGuDengJiDO entity) {
        return shiGuDengJiService.create(entity);
    }

    @PutMapping
    public Result<Void> update(@RequestBody ShiGuDengJiDO entity) {
        return shiGuDengJiService.update(entity);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        return shiGuDengJiService.delete(id);
    }
}
