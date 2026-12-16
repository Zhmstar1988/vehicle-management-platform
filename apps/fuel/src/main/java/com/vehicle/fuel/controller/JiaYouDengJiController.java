package com.vehicle.fuel.controller;

import com.vehicle.common.Result;
import com.vehicle.fuel.do.JiaYouDengJiDO;
import com.vehicle.fuel.service.JiaYouDengJiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * JiaYouDengJi Controller — 前缀: /jiayoudengji
 */
@RestController
@RequestMapping("/jiayoudengji")
public class JiaYouDengJiController {

    @Autowired
    private JiaYouDengJiService jiaYouDengJiService;

    @GetMapping("/list")
    public Result<List<JiaYouDengJiDO>> list() {
        return jiaYouDengJiService.listAll();
    }

    @GetMapping("/page")
    public Result<Map<String, Object>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return jiaYouDengJiService.page(page, size);
    }

    @GetMapping("/{id}")
    public Result<JiaYouDengJiDO> get(@PathVariable Long id) {
        return jiaYouDengJiService.getById(id);
    }

    @PostMapping
    public Result<JiaYouDengJiDO> create(@RequestBody JiaYouDengJiDO entity) {
        return jiaYouDengJiService.create(entity);
    }

    @PutMapping
    public Result<Void> update(@RequestBody JiaYouDengJiDO entity) {
        return jiaYouDengJiService.update(entity);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        return jiaYouDengJiService.delete(id);
    }
}
