package com.vehicle.employee.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.vehicle.common.Result;
import com.vehicle.employee.do.YuanGongDO;
import com.vehicle.employee.mapper.YuanGongMapper;
import com.vehicle.employee.service.YuanGongService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * YuanGongServiceImpl — 真实业务逻辑实现 (from legacy monolith db.sql)
 */
@Service
public class YuanGongServiceImpl extends ServiceImpl<YuanGongMapper, YuanGongDO>
        implements YuanGongService {

    @Override
    public Result<List<YuanGongDO>> listAll() {
        return Result.success(list(new LambdaQueryWrapper<>()));
    }

    @Override
    public Result<YuanGongDO> getById(Long id) {
        YuanGongDO entity = super.getById(id);
        if (entity == null) {
            return Result.fail(404, "记录不存在 id=" + id);
        }
        return Result.success(entity);
    }

    @Override
@Transactional
public Result<YuanGongDO> create(YuanGongDO entity) {
    // 工号唯一性校验
    long dup = this.count(new LambdaQueryWrapper<YuanGongDO>()
        .eq(YuanGongDO::getGonghao, entity.getGonghao()));
    if (dup > 0) {
        return Result.fail(400, "工号已存在: " + entity.getGonghao());
    }
    entity.setAddtime(java.time.LocalDateTime.now());
    super.save(entity);
    return Result.success(entity);
}

@Override
@Transactional
public Result<Void> update(YuanGongDO entity) {
    YuanGongDO existing = super.getById(entity.getId());
    if (existing == null) { return Result.fail(404, "员工不存在"); }
    // 工号唯一性校验（排除自己）
    long dup = this.count(new LambdaQueryWrapper<YuanGongDO>()
        .eq(YuanGongDO::getGonghao, entity.getGonghao())
        .ne(YuanGongDO::getId, entity.getId()));
    if (dup > 0) {
        return Result.fail(400, "工号已存在: " + entity.getGonghao());
    }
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
        Page<YuanGongDO> p = super.page(new Page<>(page, size), new LambdaQueryWrapper<>());
        Map<String, Object> result = new HashMap<>();
        result.put("records", p.getRecords());
        result.put("total", p.getTotal());
        result.put("page", p.getCurrent());
        result.put("size", p.getSize());
        return Result.success(result);
    }
}
