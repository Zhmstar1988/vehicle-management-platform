package com.vehicle.auth.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.vehicle.common.Result;
import com.vehicle.auth.do.TokenDO;
import java.util.List;
import java.util.Map;

public interface TokenService extends IService<TokenDO> {
    Result<List<TokenDO>> listAll();
    Result<TokenDO> getById(Long id);
    Result<TokenDO> create(TokenDO entity);
    Result<Void> update(TokenDO entity);
    Result<Void> delete(Long id);
    Result<Map<String, Object>> page(int page, int size);
}
