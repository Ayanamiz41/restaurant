package com.restaurant.entity.dto;

import lombok.Data;

@Data
public class DishFrequencyDTO {
    private String dishId;
    private String dishName;
    private int dishCount;
}
