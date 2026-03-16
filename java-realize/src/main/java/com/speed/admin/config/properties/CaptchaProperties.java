package com.speed.admin.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Data;

@Data
@ConfigurationProperties(prefix = "captcha")
public class CaptchaProperties {
    private Boolean enable;
    private String type;
    private Integer numberLength;
    private Integer charLength;
}
