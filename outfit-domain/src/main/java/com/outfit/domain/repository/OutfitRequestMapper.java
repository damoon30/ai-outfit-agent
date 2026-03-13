package com.outfit.domain.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.outfit.domain.entity.OutfitRequest;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OutfitRequestMapper extends BaseMapper<OutfitRequest> {
}
