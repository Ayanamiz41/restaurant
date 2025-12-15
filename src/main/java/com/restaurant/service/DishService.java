package com.restaurant.service;


import java.util.List;

import com.restaurant.entity.dto.DishAddDTO;
import com.restaurant.entity.po.DishInfo;
import org.springframework.web.multipart.MultipartFile;

public interface DishService {

	void add(DishAddDTO dishAddDTO);

	void updateDishInfoByDishId(DishInfo bean, String dishId);

	void deleteDishInfoByDishId(List<String> dishIds);

	void updateDishStatus(Integer status, String dishId);

	List<DishInfo> list();

	String uploadImage(MultipartFile file);
}