package com.report.graduationthesis_backend.mapper;

import com.report.graduationthesis_backend.entity.User;
import org.springframework.stereotype.Repository;

//用户Mapper接口

//标记为持久层组件，让Spring扫描并管理
@Repository
public interface UserMapper {
    //用户注册
    int insertUser(User user);

    //用户登录
    User selectUserByUserName(String userName);

    //查询个人信息
    User selectUserById(Long id);
}
