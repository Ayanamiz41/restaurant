package com.restaurant.entity.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DishVO {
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
}
