package com.restaurant.mappers;

import com.restaurant.entity.po.DishSeasonCost;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Description:  Mapper
 * @Author: false
 * @Date: 2025/12/08 08:18:37
 */
@Mapper
public interface DishSeasonCostMapper{

	/**
 	 * 根据 DishIdAndSeason 查询
 	 */
	DishSeasonCost selectByDishIdAndSeason(@Param("dishId")String dishId, @Param("season")Integer season);

	/**
 	 * 根据 DishIdAndSeason 更新
 	 */
	Integer updateByDishIdAndSeason(@Param("cost")BigDecimal cost, @Param("dishId")String dishId, @Param("season")Integer season);

	/**
 	 * 根据 DishIdAndSeason 删除
 	 */
	Integer deleteByDishIdAndSeason(@Param("dishId")String dishId, @Param("season")Integer season);

	@Select("select * from dish_season_cost where dish_id = #{dishId}")
	List<DishSeasonCost> list(String dishId);

	@Insert("INSERT INTO dish_season_cost(dish_id, season, season_cost) " +
			"VALUES(#{dishId}, #{season}, #{seasonCost})")
	void insert(DishSeasonCost bean);

    Integer countByDishId(String dishId);

	void deleteByDishIdBatch(List<String> list);
}