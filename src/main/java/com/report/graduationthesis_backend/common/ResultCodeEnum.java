package com.report.graduationthesis_backend.common;

import lombok.Getter;

//统一返回码枚举

@Getter
public enum ResultCodeEnum {
    //成功状态
    SUCCESS(200,"操作成功"),
    //失败状态
    FAIL(500,"操作失败"),
    //参数错误
    PARAM_ERROR(400,"参数非法或缺失"),
    //未登录
    NOT_LOGIN(401,"请登陆后操作"),
    //无权限
    NO_PERMISSION(403,"无权操作");

    private final Integer code;//响应状态码
    private  final String msg;//响应状态描述

    ResultCodeEnum(Integer code,String msg){
        this.code=code;
        this.msg=msg;
    }
}
