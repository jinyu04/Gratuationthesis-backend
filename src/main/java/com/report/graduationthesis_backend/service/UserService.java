package com.report.graduationthesis_backend.service;

import com.report.graduationthesis_backend.entity.User;
import com.report.graduationthesis_backend.common.Result;

//用户服务层接口

public interface UserService {

    //用户注册
    Result<?> register(User user);
    //用户登录
    Result<User> login(String userName,String password);
    //查询个人信息
    Result<User> getUserInfo(Long id);
}
