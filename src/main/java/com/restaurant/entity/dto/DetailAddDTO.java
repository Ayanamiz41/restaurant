package com.restaurant.entity.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DetailAddDTO {
    private String dishId;
    private Integer quantity;
    private BigDecimal price;
}
