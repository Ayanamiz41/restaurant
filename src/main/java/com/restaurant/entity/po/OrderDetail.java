package com.restaurant.entity.po;

import lombok.Data;

import java.io.Serializable;

import java.math.BigDecimal;


@Data
public class OrderDetail implements Serializable {
	private String orderId;
	private String dishId;
	private String dishName;
	private Integer quantity;
	private BigDecimal price;
	private BigDecimal cost;
	@Override
	public String toString() {
		return ":" + (orderId == null ? "空" : orderId) + "," + 
				":" + (dishId == null ? "空" : dishId) + "," +
				":" + (dishName == null ? "空" : dishName) + "," +
				":" + (quantity == null ? "空" : quantity) + "," + 
				":" + (price == null ? "空" : price);
		}
}