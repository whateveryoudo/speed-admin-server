package com.speed.admin.common.constant;

public interface GlobalConstants {

    // Redis key
    String GLOBAL_REDIS_KEY = "global:";

    // 存入redis前缀
    String CAPTCHA_CODE_KEY = GLOBAL_REDIS_KEY + "captcha_codes:";

    // 验证码有效期(分钟)
    
    Integer CAPTCHA_EXPIRATION = 2;
    
}
