package com.vehicle.violation.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.vehicle.common.Result;
import com.vehicle.violation.do.WeiZhangXinXiDO;
import com.vehicle.violation.mapper.WeiZhangXinXiMapper;
import com.vehicle.violation.service.WeiZhangXinXiService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * WeiZhangXinXiServiceImpl — 真实业务逻辑实现 (from legacy monolith db.sql)
 */
@Service
public class WeiZhangXinXiServiceImpl extends ServiceImpl<WeiZhangXinXiMapper, WeiZhangXinXiDO>
        implements WeiZhangXinXiService {

    @Override
    public Result<List<WeiZhangXinXiDO>> listAll() {
        return Result.success(list(new LambdaQueryWrapper<>()));
    }

    @Override
    public Result<WeiZhangXinXiDO> getById(Long id) {
        WeiZhangXinXiDO entity = super.getById(id);
        if (entity == null) {
            return Result.fail(404, "记录不存在 id=" + id);
        }
        return Result.success(entity);
    }

    @Override
@Transactional
public Result<WeiZhangXinXiDO> create(WeiZhangXinXiDO entity) {
    entity.setAddtime(java.time.LocalDateTime.now());
    super.save(entity);
    return Result.success(entity);
}
@Override
@Transactional
public Result<Void> update(WeiZhangXinXiDO entity) {
    if (super.getById(entity.getId()) == null) { return Result.fail(404, "违章记录不存在"); }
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
        Page<WeiZhangXinXiDO> p = super.page(new Page<>(page, size), new LambdaQueryWrapper<>());
        Map<String, Object> result = new HashMap<>();
        result.put("records", p.getRecords());
        result.put("total", p.getTotal());
        result.put("page", p.getCurrent());
        result.put("size", p.getSize());
        return Result.success(result);
    }
}
