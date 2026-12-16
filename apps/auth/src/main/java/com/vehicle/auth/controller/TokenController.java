package com.vehicle.auth.controller;

import com.vehicle.common.Result;
import com.vehicle.auth.do.TokenDO;
import com.vehicle.auth.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * Token Controller — 前缀: /token
 */
@RestController
@RequestMapping("/token")
public class TokenController {

    @Autowired
    private TokenService tokenService;

    @GetMapping("/list")
    public Result<List<TokenDO>> list() {
        return tokenService.listAll();
    }

    @GetMapping("/page")
    public Result<Map<String, Object>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return tokenService.page(page, size);
    }

    @GetMapping("/{id}")
    public Result<TokenDO> get(@PathVariable Long id) {
        return tokenService.getById(id);
    }

    @PostMapping
    public Result<TokenDO> create(@RequestBody TokenDO entity) {
        return tokenService.create(entity);
    }

    @PutMapping
    public Result<Void> update(@RequestBody TokenDO entity) {
        return tokenService.update(entity);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        return tokenService.delete(id);
    }
}
