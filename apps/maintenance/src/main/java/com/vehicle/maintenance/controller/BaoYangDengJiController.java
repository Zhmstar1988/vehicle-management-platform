package com.vehicle.maintenance.controller;

import com.vehicle.common.Result;
import com.vehicle.maintenance.do.BaoYangDengJiDO;
import com.vehicle.maintenance.service.BaoYangDengJiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * BaoYangDengJi Controller — 前缀: /baoyangdengji
 */
@RestController
@RequestMapping("/baoyangdengji")
public class BaoYangDengJiController {

    @Autowired
    private BaoYangDengJiService baoYangDengJiService;

    @GetMapping("/list")
    public Result<List<BaoYangDengJiDO>> list() {
        return baoYangDengJiService.listAll();
    }

    @GetMapping("/page")
    public Result<Map<String, Object>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return baoYangDengJiService.page(page, size);
    }

    @GetMapping("/{id}")
    public Result<BaoYangDengJiDO> get(@PathVariable Long id) {
        return baoYangDengJiService.getById(id);
    }

    @PostMapping
    public Result<BaoYangDengJiDO> create(@RequestBody BaoYangDengJiDO entity) {
        return baoYangDengJiService.create(entity);
    }

    @PutMapping
    public Result<Void> update(@RequestBody BaoYangDengJiDO entity) {
        return baoYangDengJiService.update(entity);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        return baoYangDengJiService.delete(id);
    }
}
