package com.vehicle.license.controller;

import com.vehicle.common.Result;
import com.vehicle.license.do.ZhengJianXinXiDO;
import com.vehicle.license.service.ZhengJianXinXiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * ZhengJianXinXi Controller — 前缀: /zhengjianxinxi
 */
@RestController
@RequestMapping("/zhengjianxinxi")
public class ZhengJianXinXiController {

    @Autowired
    private ZhengJianXinXiService zhengJianXinXiService;

    @GetMapping("/list")
    public Result<List<ZhengJianXinXiDO>> list() {
        return zhengJianXinXiService.listAll();
    }

    @GetMapping("/page")
    public Result<Map<String, Object>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return zhengJianXinXiService.page(page, size);
    }

    @GetMapping("/{id}")
    public Result<ZhengJianXinXiDO> get(@PathVariable Long id) {
        return zhengJianXinXiService.getById(id);
    }

    @PostMapping
    public Result<ZhengJianXinXiDO> create(@RequestBody ZhengJianXinXiDO entity) {
        return zhengJianXinXiService.create(entity);
    }

    @PutMapping
    public Result<Void> update(@RequestBody ZhengJianXinXiDO entity) {
        return zhengJianXinXiService.update(entity);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        return zhengJianXinXiService.delete(id);
    }
}
