package com.speed.admin.controller;

import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.speed.admin.common.constant.GlobalConstants;
import com.speed.admin.config.properties.CaptchaProperties;
import com.speed.admin.domain.vo.CaptchaVo;
import com.speed.admin.service.RedisService;
import com.speed.admin.common.utils.StringUtils;

import com.speed.admin.common.web.WaveAndCircleCaptcha;

import cn.hutool.captcha.generator.CodeGenerator;
import cn.hutool.captcha.generator.MathGenerator;
import cn.hutool.captcha.generator.RandomGenerator;
import cn.hutool.core.util.IdUtil;
import lombok.RequiredArgsConstructor;

import java.awt.Font;
import java.time.Duration;

@RestController
@RequiredArgsConstructor
public class CaptchaController {
    private final CaptchaProperties captchaProperties;
    private final RedisService redisService;

    @GetMapping("/auto/code")
    public CaptchaVo getCode() {
        if (!captchaProperties.getEnable()) {
            CaptchaVo captchaVo = new CaptchaVo();
            captchaVo.setCaptchaEnabled(false);
            return captchaVo;
        }
        return this.getCodeImpl();
    }

    public CaptchaVo getCodeImpl() {
        String uuid = IdUtil.simpleUUID();
        String vertifyKey = GlobalConstants.CAPTCHA_CODE_KEY + uuid;

        String captchaType = captchaProperties.getType();

     

        CodeGenerator codeGenerator;

        if ("math".equals(captchaType)) {
            codeGenerator = new MathGenerator(captchaProperties.getNumberLength(), false);
        } else {
            codeGenerator = new RandomGenerator(captchaProperties.getCharLength());
        }
        WaveAndCircleCaptcha captcha = new WaveAndCircleCaptcha(160, 60);
        captcha.setFont(new Font("Arial", Font.BOLD, 45));
        captcha.setGenerator(codeGenerator);
        captcha.createCode();
        String code = captcha.getCode();

        if ("math".equals(captchaType)) {
            ExpressionParser parser = new SpelExpressionParser();
            Expression exp = parser.parseExpression(StringUtils.remove(code, "="));
            String evaluated = exp.getValue(String.class);
            code = (evaluated != null) ? evaluated : "";
        }
        // 存入redis缓存
        redisService.set(vertifyKey, code, Duration.ofMinutes(GlobalConstants.CAPTCHA_EXPIRATION));


        CaptchaVo captchaVo = new CaptchaVo();

        captchaVo.setUuid(uuid);

        captchaVo.setImg(captcha.getImageBase64());

        return captchaVo;
    }

}
