package com.vehicle.vehicle.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.vehicle.common.Result;
import com.vehicle.vehicle.do.CheLiangXinXiDO;
import com.vehicle.vehicle.mapper.CheLiangXinXiMapper;
import com.vehicle.vehicle.service.CheLiangXinXiService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * CheLiangXinXiServiceImpl — 真实业务逻辑实现 (from legacy monolith db.sql)
 */
@Service
public class CheLiangXinXiServiceImpl extends ServiceImpl<CheLiangXinXiMapper, CheLiangXinXiDO>
        implements CheLiangXinXiService {

    @Override
    public Result<List<CheLiangXinXiDO>> listAll() {
        return Result.success(list(new LambdaQueryWrapper<>()));
    }

    @Override
    public Result<CheLiangXinXiDO> getById(Long id) {
        CheLiangXinXiDO entity = super.getById(id);
        if (entity == null) {
            return Result.fail(404, "记录不存在 id=" + id);
        }
        return Result.success(entity);
    }

    /** 车辆状态常量 */
public static final String STATUS_FREE = "空闲";
public static final String STATUS_OCCUPIED = "占用";
public static final String STATUS_MAINTENANCE = "维修";

@Override
@Transactional
public Result<CheLiangXinXiDO> create(CheLiangXinXiDO entity) {
    // 车牌号唯一性
    long dup = this.count(new LambdaQueryWrapper<CheLiangXinXiDO>()
        .eq(CheLiangXinXiDO::getChepaihao, entity.getChepaihao()));
    if (dup > 0) {
        return Result.fail(400, "车牌号已存在: " + entity.getChepaihao());
    }
    entity.setAddtime(java.time.LocalDateTime.now());
    if (entity.getCheliangzhuangkuang() == null) { entity.setCheliangzhuangkuang(STATUS_FREE); }
    super.save(entity);
    return Result.success(entity);
}

@Override
@Transactional
public Result<Void> update(CheLiangXinXiDO entity) {
    CheLiangXinXiDO existing = super.getById(entity.getId());
    if (existing == null) { return Result.fail(404, "车辆不存在"); }
    super.updateById(entity);
    return Result.success();
}

/**
 * 真实业务逻辑: 检查车辆是否可用 (status == 空闲)
 * Seata AT 事务链中 maintenance-service 会调用此方法
 */
public Result<Boolean> checkAvailability(Long vehicleId) {
    CheLiangXinXiDO v = super.getById(vehicleId);
    if (v == null) { return Result.fail(404, "车辆不存在 id=" + vehicleId); }
    boolean available = STATUS_FREE.equals(v.getCheliangzhuangkuang());
    return Result.success(available);
}

/**
 * 真实业务逻辑: 根据车牌号查询
 */
public Result<CheLiangXinXiDO> getByPlate(String chepaihao) {
    CheLiangXinXiDO v = this.getOne(new LambdaQueryWrapper<CheLiangXinXiDO>()
        .eq(CheLiangXinXiDO::getChepaihao, chepaihao));
    if (v == null) { return Result.fail(404, "车辆不存在 车牌号=" + chepaihao); }
    return Result.success(v);
}

/** 设置车辆状态 (Seata 事务协调调用) */
@Transactional
public Result<Void> updateStatus(Long vehicleId, String status) {
    CheLiangXinXiDO v = super.getById(vehicleId);
    if (v == null) { return Result.fail(404, "车辆不存在"); }
    v.setCheliangzhuangkuang(status);
    super.updateById(v);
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
        Page<CheLiangXinXiDO> p = super.page(new Page<>(page, size), new LambdaQueryWrapper<>());
        Map<String, Object> result = new HashMap<>();
        result.put("records", p.getRecords());
        result.put("total", p.getTotal());
        result.put("page", p.getCurrent());
        result.put("size", p.getSize());
        return Result.success(result);
    }
}
