package com.restaurant.entity.po;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;


public class DishInfo implements Serializable {
	/**
 	 * 
 	 */
	private String dishId;

	/**
 	 * 
 	 */
	private String dishName;

	/**
 	 * 
 	 */
	private BigDecimal price;

	/**
 	 * 
 	 */
	private String dishImage;

	/**
 	 * 
 	 */
	private Integer category;

	/**
 	 * 菜品状态。1：启动 ，0：禁用
 	 */
	private Integer status;


	public void setDishId(String dishId) {
		this.dishId = dishId;
	}

	public String getDishId() {
		return dishId;
	}

	public void setDishName(String dishName) {
		this.dishName = dishName;
	}

	public String getDishName() {
		return dishName;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setDishImage(String dishImage) {
		this.dishImage = dishImage;
	}

	public String getDishImage() {
		return dishImage;
	}

	public void setCategory(Integer category) {
		this.category = category;
	}

	public Integer getCategory() {
		return category;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Integer getStatus() {
		return status;
	}
	@Override
	public String toString() {
		return ":" + (dishId == null ? "空" : dishId) + "," + 
				":" + (dishName == null ? "空" : dishName) + "," + 
				":" + (price == null ? "空" : price) + "," + 
				":" + (dishImage == null ? "空" : dishImage) + "," + 
				":" + (category == null ? "空" : category) + "," +
				"菜品状态。1：启动 ，0：禁用:" + (status == null ? "空" : status);
		}
}