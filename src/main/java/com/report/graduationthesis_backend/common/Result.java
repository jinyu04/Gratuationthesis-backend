package com.report.graduationthesis_backend.common;

import lombok.Data;

//统一返回结果封装

@Data
public class Result<T> {
    private Integer code;
    private String msg;
    //响应核心业务数据
    private T data;

    private Result(){}

    //成功返回，携带业务数据
    public static <T> Result<T> success(T data)
    {
        Result<T> result =new Result<>();
        result.setCode(ResultCodeEnum.SUCCESS.getCode());
        result.setMsg(ResultCodeEnum.SUCCESS.getMsg());
        result.setData(data);
        return result;
    }

    //成功返回，不携带业务数据
    public static <T> Result<T> success(){
        return success(null);
    }
    //返回失败
    public static <T> Result<T> fail(String msg){
        Result<T> result= new Result<>();
        result.setCode(ResultCodeEnum.FAIL.getCode());
        result.setMsg(msg);
        result.setData(null);
        return result;
    }
}
