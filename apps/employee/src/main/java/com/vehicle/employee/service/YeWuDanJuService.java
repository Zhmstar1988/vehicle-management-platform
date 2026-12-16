package com.vehicle.employee.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.vehicle.common.Result;
import com.vehicle.employee.do.YeWuDanJuDO;
import java.util.List;
import java.util.Map;

public interface YeWuDanJuService extends IService<YeWuDanJuDO> {
    Result<List<YeWuDanJuDO>> listAll();
    Result<YeWuDanJuDO> getById(Long id);
    Result<YeWuDanJuDO> create(YeWuDanJuDO entity);
    Result<Void> update(YeWuDanJuDO entity);
    Result<Void> delete(Long id);
    Result<Map<String, Object>> page(int page, int size);
}
