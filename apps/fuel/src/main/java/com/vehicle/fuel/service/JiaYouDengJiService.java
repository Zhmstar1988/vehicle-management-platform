package com.vehicle.fuel.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.vehicle.common.Result;
import com.vehicle.fuel.do.JiaYouDengJiDO;
import java.util.List;
import java.util.Map;

public interface JiaYouDengJiService extends IService<JiaYouDengJiDO> {
    Result<List<JiaYouDengJiDO>> listAll();
    Result<JiaYouDengJiDO> getById(Long id);
    Result<JiaYouDengJiDO> create(JiaYouDengJiDO entity);
    Result<Void> update(JiaYouDengJiDO entity);
    Result<Void> delete(Long id);
    Result<Map<String, Object>> page(int page, int size);
}
