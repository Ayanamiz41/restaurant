package com.restaurant.entity.dto;

import lombok.Data;

@Data
public class RegisterDTO {
    private String username;
    private String password;
    private String avatar;
    private String email;
    private Integer role;
}
