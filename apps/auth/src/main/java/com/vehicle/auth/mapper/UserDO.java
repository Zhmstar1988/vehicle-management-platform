package com.vehicle.auth.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vehicle.auth.do.UserDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<UserDO> {
}
