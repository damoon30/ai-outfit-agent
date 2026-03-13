package com.outfit.domain.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.outfit.domain.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
