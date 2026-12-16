package com.vehicle.license.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.vehicle.common.Result;
import com.vehicle.license.do.ZhengJianXinXiDO;
import java.util.List;
import java.util.Map;

public interface ZhengJianXinXiService extends IService<ZhengJianXinXiDO> {
    Result<List<ZhengJianXinXiDO>> listAll();
    Result<ZhengJianXinXiDO> getById(Long id);
    Result<ZhengJianXinXiDO> create(ZhengJianXinXiDO entity);
    Result<Void> update(ZhengJianXinXiDO entity);
    Result<Void> delete(Long id);
    Result<Map<String, Object>> page(int page, int size);
}
