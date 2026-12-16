package com.vehicle.maintenance.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.vehicle.common.Result;
import com.vehicle.maintenance.do.WeiXiuDengJiDO;
import java.util.List;
import java.util.Map;

public interface WeiXiuDengJiService extends IService<WeiXiuDengJiDO> {
    Result<List<WeiXiuDengJiDO>> listAll();
    Result<WeiXiuDengJiDO> getById(Long id);
    Result<WeiXiuDengJiDO> create(WeiXiuDengJiDO entity);
    Result<Void> update(WeiXiuDengJiDO entity);
    Result<Void> delete(Long id);
    Result<Map<String, Object>> page(int page, int size);
}
