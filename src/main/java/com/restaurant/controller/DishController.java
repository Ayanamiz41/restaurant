package com.restaurant.controller;


import java.util.Arrays;
import java.util.List;

import com.restaurant.entity.dto.DishAddDTO;
import com.restaurant.entity.vo.DishVO;
import com.restaurant.service.DishService;
import com.restaurant.entity.vo.ResponseVO;
import com.restaurant.entity.po.DishInfo;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

@RestController
@RequestMapping("/dish")
public class DishController extends ABaseController{

	@Resource
	private DishService dishService;

	@RequestMapping("/list")
	public ResponseVO list() {
		List<DishInfo> list = dishService.list();
		return getSuccessResponseVO(list);
	}


	@RequestMapping("/add")
	public ResponseVO add(@RequestBody DishAddDTO dishAddDTO) {
		this.dishService.add(dishAddDTO);
		return getSuccessResponseVO(null);
	}

	@PostMapping("/image")
	public ResponseVO uploadImage(@RequestParam MultipartFile file) {
		String url = dishService.uploadImage(file);
		return getSuccessResponseVO(url);
	}

	@RequestMapping("/edit")
	public ResponseVO updateDishInfoByDishId(@RequestBody DishInfo dishInfo) {
		this.dishService.updateDishInfoByDishId(dishInfo, dishInfo.getDishId());
		return getSuccessResponseVO(null);
	}


	@RequestMapping("/delete")
	public ResponseVO deleteDishInfoByDishId(@RequestParam String dishIds) {
		List<String> idList = Arrays.asList(dishIds.split(","));
		this.dishService.deleteDishInfoByDishId(idList);
		return getSuccessResponseVO(null);
	}

	@PostMapping("/status/{status}")
	public ResponseVO updateDishStatus(@PathVariable Integer status, @RequestParam String dishId) {
		dishService.updateDishStatus(status,dishId);
		return getSuccessResponseVO(null);
	}

}