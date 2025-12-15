package com.restaurant.controller;


import com.restaurant.entity.dto.SeasonCostDeleteDTO;
import com.restaurant.service.DishSeasonCostService;
import com.restaurant.entity.vo.ResponseVO;
import com.restaurant.entity.po.DishSeasonCost;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/season")
public class DishSeasonCostController extends ABaseController{

	@Resource
	private DishSeasonCostService dishSeasonCostService;

	@RequestMapping("/{dishId}/list")
	public ResponseVO list(@PathVariable String dishId) {
		return getSuccessResponseVO(dishSeasonCostService.list(dishId));
	}

	@RequestMapping("/add")
	public ResponseVO add(@RequestBody DishSeasonCost bean) {
		this.dishSeasonCostService.add(bean);
		return getSuccessResponseVO(null);
	}


	@RequestMapping("/edit")
	public ResponseVO updateDishSeasonCostByDishIdAndSeason(@RequestBody DishSeasonCost bean) {
		this.dishSeasonCostService.updateDishSeasonCostByDishIdAndSeason(bean.getSeasonCost(), bean.getDishId(), bean.getSeason());
		return getSuccessResponseVO(null);
}

	@RequestMapping("/delete")
	public ResponseVO deleteDishSeasonCostByDishIdAndSeason(@RequestBody SeasonCostDeleteDTO dto) {
		this.dishSeasonCostService.deleteDishSeasonCostByDishIdAndSeason(dto.getDishId(), dto.getSeason());
		return getSuccessResponseVO(null);
}
}