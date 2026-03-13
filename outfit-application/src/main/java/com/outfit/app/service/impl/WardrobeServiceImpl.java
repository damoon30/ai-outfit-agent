package com.outfit.app.service.impl;

import com.outfit.api.dto.AddWardrobeItemRequest;
import com.outfit.api.vo.WardrobeItemVO;
import com.outfit.app.service.WardrobeService;
import com.outfit.domain.entity.WardrobeItem;
import com.outfit.domain.repository.WardrobeItemMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WardrobeServiceImpl implements WardrobeService {
    
    private final WardrobeItemMapper wardrobeItemMapper;
    
    @Override
    public WardrobeItemVO addItem(AddWardrobeItemRequest request) {
        WardrobeItem item = new WardrobeItem();
        BeanUtils.copyProperties(request, item);
        item.setIsAvailable(1);
        wardrobeItemMapper.insert(item);
        
        WardrobeItemVO vo = new WardrobeItemVO();
        BeanUtils.copyProperties(item, vo);
        return vo;
    }
    
    @Override
    public List<WardrobeItemVO> getItems(Long userId) {
        List<WardrobeItem> items = wardrobeItemMapper.selectByUserId(userId);
        return items.stream().map(item -> {
            WardrobeItemVO vo = new WardrobeItemVO();
            BeanUtils.copyProperties(item, vo);
            return vo;
        }).collect(Collectors.toList());
    }
}
