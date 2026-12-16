package com.vehicle.auth.controller;

import com.vehicle.common.Result;
import com.vehicle.auth.do.UserDO;
import com.vehicle.auth.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * User Controller — 前缀: /users
 */
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/list")
    public Result<List<UserDO>> list() {
        return userService.listAll();
    }

    @GetMapping("/page")
    public Result<Map<String, Object>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return userService.page(page, size);
    }

    @GetMapping("/{id}")
    public Result<UserDO> get(@PathVariable Long id) {
        return userService.getById(id);
    }

    @PostMapping
    public Result<UserDO> create(@RequestBody UserDO entity) {
        return userService.create(entity);
    }

    @PutMapping
    public Result<Void> update(@RequestBody UserDO entity) {
        return userService.update(entity);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        return userService.delete(id);
    }
}
