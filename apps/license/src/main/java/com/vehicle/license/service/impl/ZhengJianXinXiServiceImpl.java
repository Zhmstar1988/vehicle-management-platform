package com.vehicle.license.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.vehicle.common.Result;
import com.vehicle.license.do.ZhengJianXinXiDO;
import com.vehicle.license.mapper.ZhengJianXinXiMapper;
import com.vehicle.license.service.ZhengJianXinXiService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ZhengJianXinXiServiceImpl — 真实业务逻辑实现 (from legacy monolith db.sql)
 */
@Service
public class ZhengJianXinXiServiceImpl extends ServiceImpl<ZhengJianXinXiMapper, ZhengJianXinXiDO>
        implements ZhengJianXinXiService {

    @Override
    public Result<List<ZhengJianXinXiDO>> listAll() {
        return Result.success(list(new LambdaQueryWrapper<>()));
    }

    @Override
    public Result<ZhengJianXinXiDO> getById(Long id) {
        ZhengJianXinXiDO entity = super.getById(id);
        if (entity == null) {
            return Result.fail(404, "记录不存在 id=" + id);
        }
        return Result.success(entity);
    }

    @Override
@Transactional
public Result<ZhengJianXinXiDO> create(ZhengJianXinXiDO entity) {
    entity.setAddtime(java.time.LocalDateTime.now());
    super.save(entity);
    return Result.success(entity);
}

@Override
@Transactional
public Result<Void> update(ZhengJianXinXiDO entity) {
    if (super.getById(entity.getId()) == null) { return Result.fail(404, "证件不存在"); }
    super.updateById(entity);
    return Result.success();
}

/**
 * 真实业务逻辑: 检查证件是否过期 (Seata 事务链调用)
 */
public Result<Boolean> checkValidity(Long licenseId) {
    ZhengJianXinXiDO lic = super.getById(licenseId);
    if (lic == null) { return Result.fail(404, "证件不存在"); }
    if (lic.getYouxiaoriqi() == null) { return Result.fail(400, "证件未设置有效期"); }
    boolean valid = !lic.getYouxiaoriqi().isBefore(java.time.LocalDate.now());
    return Result.success(valid);
}

/** 根据工号查询证件 */
public Result<ZhengJianXinXiDO> getByGonghao(String gonghao) {
    ZhengJianXinXiDO lic = this.getOne(new LambdaQueryWrapper<ZhengJianXinXiDO>()
        .eq(ZhengJianXinXiDO::getGonghao, gonghao));
    if (lic == null) { return Result.fail(404, "证件不存在 工号=" + gonghao); }
    return Result.success(lic);
}

/** 查询即将过期的证件（30天内）*/
public Result<List<ZhengJianXinXiDO>> findExpiringSoon() {
    java.time.LocalDate today = java.time.LocalDate.now();
    java.time.LocalDate threshold = today.plusDays(30);
    List<ZhengJianXinXiDO> list = this.list(new LambdaQueryWrapper<ZhengJianXinXiDO>()
        .ge(ZhengJianXinXiDO::getYouxiaoriqi, today)
        .le(ZhengJianXinXiDO::getYouxiaoriqi, threshold));
    return Result.success(list);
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
        Page<ZhengJianXinXiDO> p = super.page(new Page<>(page, size), new LambdaQueryWrapper<>());
        Map<String, Object> result = new HashMap<>();
        result.put("records", p.getRecords());
        result.put("total", p.getTotal());
        result.put("page", p.getCurrent());
        result.put("size", p.getSize());
        return Result.success(result);
    }
}
