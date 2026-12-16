package com.vehicle.employee.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.vehicle.common.Result;
import com.vehicle.employee.do.YuanGongDO;
import java.util.List;
import java.util.Map;

public interface YuanGongService extends IService<YuanGongDO> {
    Result<List<YuanGongDO>> listAll();
    Result<YuanGongDO> getById(Long id);
    Result<YuanGongDO> create(YuanGongDO entity);
    Result<Void> update(YuanGongDO entity);
    Result<Void> delete(Long id);
    Result<Map<String, Object>> page(int page, int size);
}
