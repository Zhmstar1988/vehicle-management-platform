package com.vehicle.violation.controller;

import com.vehicle.common.Result;
import com.vehicle.violation.do.WeiZhangXinXiDO;
import com.vehicle.violation.service.WeiZhangXinXiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * WeiZhangXinXi Controller — 前缀: /weizhangxinxi
 */
@RestController
@RequestMapping("/weizhangxinxi")
public class WeiZhangXinXiController {

    @Autowired
    private WeiZhangXinXiService weiZhangXinXiService;

    @GetMapping("/list")
    public Result<List<WeiZhangXinXiDO>> list() {
        return weiZhangXinXiService.listAll();
    }

    @GetMapping("/page")
    public Result<Map<String, Object>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return weiZhangXinXiService.page(page, size);
    }

    @GetMapping("/{id}")
    public Result<WeiZhangXinXiDO> get(@PathVariable Long id) {
        return weiZhangXinXiService.getById(id);
    }

    @PostMapping
    public Result<WeiZhangXinXiDO> create(@RequestBody WeiZhangXinXiDO entity) {
        return weiZhangXinXiService.create(entity);
    }

    @PutMapping
    public Result<Void> update(@RequestBody WeiZhangXinXiDO entity) {
        return weiZhangXinXiService.update(entity);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        return weiZhangXinXiService.delete(id);
    }
}
