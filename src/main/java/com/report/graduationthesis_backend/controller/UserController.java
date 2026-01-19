package com.report.graduationthesis_backend.controller;

import com.report.graduationthesis_backend.common.Result;
import com.report.graduationthesis_backend.entity.User;
import com.report.graduationthesis_backend.mapper.UserMapper;
import com.report.graduationthesis_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

//用户控制层

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    //用户注册接口
    @PostMapping("/register")
    public Result<?> register(@RequestBody User user){
        return userService.register(user);
    }

    //用户登录接口
    @PostMapping("/login")
    public Result<User> login(@RequestParam String userName,@RequestParam String password){
        return userService.login(userName,password);
    }

    //查询个人信息接口
    @GetMapping("/info/{id}")
    public Result<User> getUserInfo(@PathVariable Long id){
        return userService.getUserInfo(id);
    }
}
