package com.outfit.domain.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.outfit.domain.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {
    
    @Select("SELECT * FROM product WHERE category = #{category} AND status = 1 LIMIT #{limit}")
    List<Product> selectByCategory(String category, int limit);
}
