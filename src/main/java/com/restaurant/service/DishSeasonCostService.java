package com.restaurant.service;

import com.restaurant.entity.po.DishSeasonCost;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Description:  Service
 * @Author: false
 * @Date: 2025/12/08 08:18:37
 */
public interface DishSeasonCostService{

	/**
 	 * 新增
 	 */
	void add(DishSeasonCost bean);


	/**
 	 * 根据 DishIdAndSeason 更新
 	 */
	void updateDishSeasonCostByDishIdAndSeason(BigDecimal cost, String dishId, Integer season);

	/**
 	 * 根据 DishIdAndSeason 删除
 	 */
	void deleteDishSeasonCostByDishIdAndSeason(String dishId, Integer season);

	List<DishSeasonCost> list(String dishId);
}