package com.speed.admin.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.speed.admin.dto.LoginReponse;
import com.speed.admin.dto.LoginRequest;


@RestController
@RequestMapping("/api")
public class AuthController {

    @PostMapping("/login")
    public LoginReponse login(@RequestBody LoginRequest reqIn) {
        String username = reqIn.getUsername();
        String resMsg = String.format("%s 登录成功!", username);
        return new LoginReponse(resMsg);
    }
}
