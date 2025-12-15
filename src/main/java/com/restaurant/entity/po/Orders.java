package com.restaurant.entity.po;

import java.io.Serializable;

import com.restaurant.enums.DateTimePatternEnum;
import com.restaurant.utils.DateUtils;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;

@Data
public class Orders implements Serializable {
	/**
 	 * 
 	 */
	private String orderId;

	/**
 	 * 
 	 */
	private Integer tableNumber;

	/**
 	 * 
 	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date orderTime;

	/**
 	 * 
 	 */
	private BigDecimal totalAmount;

	/**
 	 * 订单状态。1表示进行中，2表示已完成，3表示已取消.
 	 */
	private Integer status;

	/**
 	 * 流水号(每天从1递增)
 	 */
	private Integer serialNumber;

	@Override
	public String toString() {
		return ":" + (orderId == null ? "空" : orderId) + "," + 
				":" + (tableNumber == null ? "空" : tableNumber) + "," + 
				":" + (orderTime == null ? "空" : DateUtils.format(orderTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern())) + "," + 
				":" + (totalAmount == null ? "空" : totalAmount) + "," + 
				"订单状态。1表示进行中，2表示已完成，3表示已取消.:" + (status == null ? "空" : status) + "," + 
				"流水号(每天从1递增):" + (serialNumber == null ? "空" : serialNumber);
		}
}