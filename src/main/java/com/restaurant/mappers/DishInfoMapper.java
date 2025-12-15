package com.restaurant.mappers;

import com.restaurant.entity.po.DishInfo;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DishInfoMapper{


	DishInfo selectByDishId(@Param("dishId")String dishId);


	Integer updateByDishId(@Param("bean") DishInfo t, @Param("dishId")String dishId);


	Integer deleteByDishIdBatch(@Param("list") List<String> list);

	@Insert("INSERT INTO dish_info(dish_id, dish_name, price, dish_image, category, status) " +
			"VALUES(#{dishId}, #{dishName}, #{price}, #{dishImage}, #{category}, #{status})")
	void insert(DishInfo dishInfo);

	@Update("update dish_info set status = #{status} where dish_id = #{dishId}")
	void updateStatusByDishId(Integer status, String dishId);

	List<DishInfo> list();

	@Select(" SELECT dish_image FROM dish_info WHERE dish_image IS NOT NULL")
	List<String> selectAllImagePaths();
}