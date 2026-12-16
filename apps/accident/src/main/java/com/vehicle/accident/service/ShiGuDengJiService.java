package com.vehicle.accident.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.vehicle.common.Result;
import com.vehicle.accident.do.ShiGuDengJiDO;
import java.util.List;
import java.util.Map;

public interface ShiGuDengJiService extends IService<ShiGuDengJiDO> {
    Result<List<ShiGuDengJiDO>> listAll();
    Result<ShiGuDengJiDO> getById(Long id);
    Result<ShiGuDengJiDO> create(ShiGuDengJiDO entity);
    Result<Void> update(ShiGuDengJiDO entity);
    Result<Void> delete(Long id);
    Result<Map<String, Object>> page(int page, int size);
}
