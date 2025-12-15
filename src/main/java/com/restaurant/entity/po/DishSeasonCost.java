package com.restaurant.entity.po;

import java.io.Serializable;

import java.math.BigDecimal;


public class DishSeasonCost implements Serializable {
	/**
 	 * 
 	 */
	private String dishId;

	/**
 	 * 1-春, 2-夏, 3-秋, 4-冬
 	 */
	private Integer season;

	/**
 	 * 
 	 */
	private BigDecimal seasonCost;


	public void setDishId(String dishId) {
		this.dishId = dishId;
	}

	public String getDishId() {
		return dishId;
	}

	public void setSeason(Integer season) {
		this.season = season;
	}

	public Integer getSeason() {
		return season;
	}

	public void setSeasonCost(BigDecimal seasonCost) {
		this.seasonCost = seasonCost;
	}

	public BigDecimal getSeasonCost() {
		return seasonCost;
	}
	@Override
	public String toString() {
		return ":" + (dishId == null ? "空" : dishId) + "," + 
				"1-春, 2-夏, 3-秋, 4-冬:" + (season == null ? "空" : season) + "," + 
				":" + (seasonCost == null ? "空" : seasonCost);
		}
}