package com.vehicle.maintenance.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.vehicle.common.Result;
import com.vehicle.maintenance.do.BaoYangDengJiDO;
import java.util.List;
import java.util.Map;

public interface BaoYangDengJiService extends IService<BaoYangDengJiDO> {
    Result<List<BaoYangDengJiDO>> listAll();
    Result<BaoYangDengJiDO> getById(Long id);
    Result<BaoYangDengJiDO> create(BaoYangDengJiDO entity);
    Result<Void> update(BaoYangDengJiDO entity);
    Result<Void> delete(Long id);
    Result<Map<String, Object>> page(int page, int size);
}
