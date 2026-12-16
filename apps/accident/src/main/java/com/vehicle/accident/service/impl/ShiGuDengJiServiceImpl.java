package com.vehicle.accident.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.vehicle.common.Result;
import com.vehicle.accident.do.ShiGuDengJiDO;
import com.vehicle.accident.mapper.ShiGuDengJiMapper;
import com.vehicle.accident.service.ShiGuDengJiService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ShiGuDengJiServiceImpl — 真实业务逻辑实现 (from legacy monolith db.sql)
 */
@Service
public class ShiGuDengJiServiceImpl extends ServiceImpl<ShiGuDengJiMapper, ShiGuDengJiDO>
        implements ShiGuDengJiService {

    @Override
    public Result<List<ShiGuDengJiDO>> listAll() {
        return Result.success(list(new LambdaQueryWrapper<>()));
    }

    @Override
    public Result<ShiGuDengJiDO> getById(Long id) {
        ShiGuDengJiDO entity = super.getById(id);
        if (entity == null) {
            return Result.fail(404, "记录不存在 id=" + id);
        }
        return Result.success(entity);
    }

    @Override
@Transactional
public Result<ShiGuDengJiDO> create(ShiGuDengJiDO entity) {
    entity.setAddtime(java.time.LocalDateTime.now());
    super.save(entity);
    return Result.success(entity);
}
@Override
@Transactional
public Result<Void> update(ShiGuDengJiDO entity) {
    if (super.getById(entity.getId()) == null) { return Result.fail(404, "事故记录不存在"); }
    super.updateById(entity);
    return Result.success();
}

    @Override
    @Transactional
    public Result<Void> delete(Long id) {
        if (!super.removeById(id)) {
            return Result.fail(404, "删除失败 id=" + id);
        }
        return Result.success();
    }

    @Override
    public Result<Map<String, Object>> page(int page, int size) {
        Page<ShiGuDengJiDO> p = super.page(new Page<>(page, size), new LambdaQueryWrapper<>());
        Map<String, Object> result = new HashMap<>();
        result.put("records", p.getRecords());
        result.put("total", p.getTotal());
        result.put("page", p.getCurrent());
        result.put("size", p.getSize());
        return Result.success(result);
    }
}
