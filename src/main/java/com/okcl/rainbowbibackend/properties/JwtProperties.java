package com.okcl.rainbowbibackend.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties("jwt")
public class JwtProperties {
    private String secretKey;
    private long ttlMillis;
    private String header;
}
