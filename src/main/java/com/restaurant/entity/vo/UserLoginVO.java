package com.restaurant.entity.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserLoginVO {
    /**
     *
     */
    private String userId;

    /**
     *
     */
    private String username;

    /**
     *
     */
    private String avatar;

    /**
     *
     */
    private Integer role;

    private String token;
}
