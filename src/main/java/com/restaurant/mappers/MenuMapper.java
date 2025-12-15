package com.restaurant.mappers;

import com.restaurant.entity.vo.DishVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MenuMapper {
    List<DishVO> listBySeason(Integer season);
    List<DishVO> RecommendBySeason(Integer season);
}
