package com.vehicle.auth.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vehicle.auth.do.TokenDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TokenMapper extends BaseMapper<TokenDO> {
}
