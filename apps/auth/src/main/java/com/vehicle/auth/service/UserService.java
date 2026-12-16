package com.vehicle.auth.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.vehicle.common.Result;
import com.vehicle.auth.do.UserDO;
import java.util.List;
import java.util.Map;

public interface UserService extends IService<UserDO> {
    Result<List<UserDO>> listAll();
    Result<UserDO> getById(Long id);
    Result<UserDO> create(UserDO entity);
    Result<Void> update(UserDO entity);
    Result<Void> delete(Long id);
    Result<Map<String, Object>> page(int page, int size);
}
