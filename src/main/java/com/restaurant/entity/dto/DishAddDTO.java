package com.restaurant.entity.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DishAddDTO {
    private String dishName;
    private BigDecimal price;
    private String dishImage;
    private Integer category;
    private Integer status;
}
