package com.outfit.domain.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.outfit.domain.entity.WardrobeItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface WardrobeItemMapper extends BaseMapper<WardrobeItem> {
    
    @Select("SELECT * FROM wardrobe_item WHERE user_id = #{userId} AND deleted = 0")
    List<WardrobeItem> selectByUserId(Long userId);
}
