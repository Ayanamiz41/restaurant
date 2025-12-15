package com.restaurant.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "restaurant.jwt")
@Data
public class JwtProperties {

    private String jwtSecretKey;
    private long jwtTtl;
    private String jwtTokenName;

}
