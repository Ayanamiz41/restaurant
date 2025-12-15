package com.restaurant.service.impl;

import com.restaurant.entity.vo.DishVO;
import com.restaurant.exception.BusinessException;
import com.restaurant.mappers.MenuMapper;
import com.restaurant.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuServiceImpl implements MenuService {

    @Autowired
    private MenuMapper menuMapper;

    @Override
    public List<DishVO> listBySeason(Integer season){
        // season 必须是 1、2、3、4
        if (season == null || season < 1 || season > 4) {
            throw new BusinessException("季节参数错误，season 必须是 1-4");
        }
        return  menuMapper.listBySeason(season);
    }

    @Override
    public List<DishVO> RecommendBySeason(Integer season) {
        // season 必须是 1、2、3、4
        if (season == null || season < 1 || season > 4) {
            throw new BusinessException("季节参数错误，season 必须是 1-4");
        }
        List<DishVO> dishVOList = menuMapper.RecommendBySeason(season);
        return dishVOList;
    }
}
