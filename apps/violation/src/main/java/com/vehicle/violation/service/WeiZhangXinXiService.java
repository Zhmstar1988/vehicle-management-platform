package com.vehicle.violation.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.vehicle.common.Result;
import com.vehicle.violation.do.WeiZhangXinXiDO;
import java.util.List;
import java.util.Map;

public interface WeiZhangXinXiService extends IService<WeiZhangXinXiDO> {
    Result<List<WeiZhangXinXiDO>> listAll();
    Result<WeiZhangXinXiDO> getById(Long id);
    Result<WeiZhangXinXiDO> create(WeiZhangXinXiDO entity);
    Result<Void> update(WeiZhangXinXiDO entity);
    Result<Void> delete(Long id);
    Result<Map<String, Object>> page(int page, int size);
}
