package com.vehicle.vehicle.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.vehicle.common.Result;
import com.vehicle.vehicle.do.CheLiangXinXiDO;
import java.util.List;
import java.util.Map;

public interface CheLiangXinXiService extends IService<CheLiangXinXiDO> {
    Result<List<CheLiangXinXiDO>> listAll();
    Result<CheLiangXinXiDO> getById(Long id);
    Result<CheLiangXinXiDO> create(CheLiangXinXiDO entity);
    Result<Void> update(CheLiangXinXiDO entity);
    Result<Void> delete(Long id);
    Result<Map<String, Object>> page(int page, int size);
}
