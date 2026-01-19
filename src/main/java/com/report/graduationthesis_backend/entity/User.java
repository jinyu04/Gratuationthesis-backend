package com.report.graduationthesis_backend.entity;

import lombok.Data;
import java.util.Date;

//用户实体类，对应数据库表
@Data
public class User {
    private long id;        //用户ID（主键，自增）
    private String userName;//用户名（账号，用于登录）
    private String password;//密码
    private String realName;//真实姓名
    private String phone;   //手机号码
    private String avatar;  //头像地址（允许用户上传头像）
    private Date createTime;//创建时间（注册时间，由数据库自动填充）
    private Date updateTime;//更新时间（数据库自动更新，同步用户信息修改时间）
    private Integer status; //用户状态（1：正常，0：禁用，默认1）
}
