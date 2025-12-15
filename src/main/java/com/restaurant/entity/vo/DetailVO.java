package com.restaurant.entity.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DetailVO {
    private String dishId;
    private String dishName;
    private Integer quantity;
    private BigDecimal price;
}
