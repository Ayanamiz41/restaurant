package com.restaurant.service;

import com.restaurant.entity.vo.DishVO;

import java.util.List;

public interface MenuService {
    List<DishVO> listBySeason(Integer season);
    List<DishVO> RecommendBySeason(Integer season);

}
