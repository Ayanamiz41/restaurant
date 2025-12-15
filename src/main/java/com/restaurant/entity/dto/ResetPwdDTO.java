package com.restaurant.entity.dto;

import lombok.Data;

@Data
public class ResetPwdDTO {
    private String username;
    private String oldPassword;
    private String newPassword;
}
