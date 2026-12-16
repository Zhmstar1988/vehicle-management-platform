package com.vehicle.employee.controller;

import com.vehicle.common.Result;
import com.vehicle.employee.do.YeWuDanJuDO;
import com.vehicle.employee.service.YeWuDanJuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * YeWuDanJu Controller — 前缀: /yewudanju
 */
@RestController
@RequestMapping("/yewudanju")
public class YeWuDanJuController {

    @Autowired
    private YeWuDanJuService yeWuDanJuService;

    @GetMapping("/list")
    public Result<List<YeWuDanJuDO>> list() {
        return yeWuDanJuService.listAll();
    }

    @GetMapping("/page")
    public Result<Map<String, Object>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return yeWuDanJuService.page(page, size);
    }

    @GetMapping("/{id}")
    public Result<YeWuDanJuDO> get(@PathVariable Long id) {
        return yeWuDanJuService.getById(id);
    }

    @PostMapping
    public Result<YeWuDanJuDO> create(@RequestBody YeWuDanJuDO entity) {
        return yeWuDanJuService.create(entity);
    }

    @PutMapping
    public Result<Void> update(@RequestBody YeWuDanJuDO entity) {
        return yeWuDanJuService.update(entity);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        return yeWuDanJuService.delete(id);
    }
}
