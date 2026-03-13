package com.outfit.app.service;

import com.outfit.api.dto.AddWardrobeItemRequest;
import com.outfit.api.vo.WardrobeItemVO;
import java.util.List;

/**
 * 衣柜服务
 */
public interface WardrobeService {
    
    /**
     * 添加单品
     */
    WardrobeItemVO addItem(AddWardrobeItemRequest request);
    
    /**
     * 查询用户衣柜
     */
    List<WardrobeItemVO> getItems(Long userId);
}
