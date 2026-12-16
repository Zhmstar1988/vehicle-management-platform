package com.vehicle.maintenance.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.vehicle.common.Result;
import com.vehicle.maintenance.do.WeiXiuDengJiDO;
import com.vehicle.maintenance.mapper.WeiXiuDengJiMapper;
import com.vehicle.maintenance.service.WeiXiuDengJiService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * WeiXiuDengJiServiceImpl — 真实业务逻辑实现 (from legacy monolith db.sql)
 */
@Service
public class WeiXiuDengJiServiceImpl extends ServiceImpl<WeiXiuDengJiMapper, WeiXiuDengJiDO>
        implements WeiXiuDengJiService {

    @Override
    public Result<List<WeiXiuDengJiDO>> listAll() {
        return Result.success(list(new LambdaQueryWrapper<>()));
    }

    @Override
    public Result<WeiXiuDengJiDO> getById(Long id) {
        WeiXiuDengJiDO entity = super.getById(id);
        if (entity == null) {
            return Result.fail(404, "记录不存在 id=" + id);
        }
        return Result.success(entity);
    }

    @Override
@Transactional
public Result<WeiXiuDengJiDO> create(WeiXiuDengJiDO entity) {
    if (entity.getBianhao() != null) {
        long dup = this.count(new LambdaQueryWrapper<WeiXiuDengJiDO>()
            .eq(WeiXiuDengJiDO::getBianhao, entity.getBianhao()));
        if (dup > 0) { return Result.fail(400, "维修编号已存在: " + entity.getBianhao()); }
    }
    entity.setAddtime(java.time.LocalDateTime.now());
    super.save(entity);
    return Result.success(entity);
}

@Override
@Transactional
public Result<Void> update(WeiXiuDengJiDO entity) {
    if (super.getById(entity.getId()) == null) { return Result.fail(404, "维修记录不存在"); }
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
        Page<WeiXiuDengJiDO> p = super.page(new Page<>(page, size), new LambdaQueryWrapper<>());
        Map<String, Object> result = new HashMap<>();
        result.put("records", p.getRecords());
        result.put("total", p.getTotal());
        result.put("page", p.getCurrent());
        result.put("size", p.getSize());
        return Result.success(result);
    }
}
