package com.report.graduationthesis_backend.service.impl;

import com.report.graduationthesis_backend.common.Result;
import com.report.graduationthesis_backend.entity.User;
import com.report.graduationthesis_backend.mapper.UserMapper;
import com.report.graduationthesis_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

//用户服务层实现类

@Service
public class UserServiceImpl implements UserService {
    //注入UserMapper操作数据库
    @Autowired
    private UserMapper userMapper;

    @Override
    public Result<?> register(User user){
        //后续完善：参数校验、用户名唯一性校验、密码加密、调用mapper.insertUser
        try{
            int result=userMapper.insertUser(user);
            return result>0?Result.success():Result.fail("用户注册失败");
        } catch(Exception e){
            return Result.fail("用户注册异常" + e.getMessage());
        }
    }
    @Override
    public Result<User> login(String userName,String password){
        //后续完善：参数校验、查询用户、密码对比
        User user=userMapper.selectUserByUserName(userName);
        if(user==null) {
            return Result.fail("用户名不存在");
        }
        //临时：未加密密码比对，后续需修改为加密比对
        if(!password.equals(user.getPassword())){
            return Result.fail("密码错误");
        }
        return Result.success(user);
    }
    @Override
    public Result<User> getUserInfo(Long id){
        //后续完善：参数校验
        User user=userMapper.selectUserById(id);
        return user!=null?Result.success(user):Result.fail("用户信息不存在");
    }
}
