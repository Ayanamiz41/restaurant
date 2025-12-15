package com.restaurant.entity.po;

import lombok.Data;

@Data
public class DishFrequencyDetail {
    private String reportId;
    private String dishId;
    private String dishName;
    private int dishCount;
}
