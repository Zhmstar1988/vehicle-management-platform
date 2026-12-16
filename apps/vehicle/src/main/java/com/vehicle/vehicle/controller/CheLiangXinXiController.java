package com.vehicle.vehicle.controller;

import com.vehicle.common.Result;
import com.vehicle.vehicle.do.CheLiangXinXiDO;
import com.vehicle.vehicle.service.CheLiangXinXiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * CheLiangXinXi Controller — 前缀: /cheliangxinxi
 */
@RestController
@RequestMapping("/cheliangxinxi")
public class CheLiangXinXiController {

    @Autowired
    private CheLiangXinXiService cheLiangXinXiService;

    @GetMapping("/list")
    public Result<List<CheLiangXinXiDO>> list() {
        return cheLiangXinXiService.listAll();
    }

    @GetMapping("/page")
    public Result<Map<String, Object>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return cheLiangXinXiService.page(page, size);
    }

    @GetMapping("/{id}")
    public Result<CheLiangXinXiDO> get(@PathVariable Long id) {
        return cheLiangXinXiService.getById(id);
    }

    @PostMapping
    public Result<CheLiangXinXiDO> create(@RequestBody CheLiangXinXiDO entity) {
        return cheLiangXinXiService.create(entity);
    }

    @PutMapping
    public Result<Void> update(@RequestBody CheLiangXinXiDO entity) {
        return cheLiangXinXiService.update(entity);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        return cheLiangXinXiService.delete(id);
    }
}
