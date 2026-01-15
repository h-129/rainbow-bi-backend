package com.okcl.rainbowbibackend.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties("ignore")
@Data
public class IgnoreUrlProperties {
    private List<String> url;
}
