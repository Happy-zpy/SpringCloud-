package com.atguigu.cloud.resp;


import lombok.Data;
import lombok.experimental.Accessors;

/**
 * author zpy
 * 2026/3/9
 */

@Data
@Accessors(chain = true)
public class ResultData<T> {
    private  String code;
    private  String message;
    private  Long timestamp;
    private  T data;

    public ResultData(){
        this.timestamp = System.currentTimeMillis();
    }

    public static <T> ResultData<T> builder(ReturnCodeEnum codeEnum){
        ResultData<T> resultData = new ResultData<T>();
        resultData.setCode(codeEnum.getCode());
        resultData.setMessage(codeEnum.getMessage());
        return resultData;
    }

    public  static <T> ResultData<T> ok(){
        return ResultData.builder(ReturnCodeEnum.RC200);
    }

    public static <T> ResultData<T> fail(String code){
        return ResultData.builder(ReturnCodeEnum.getReturnCodeEnumV2(code));
    }

    public static <T> ResultData<T> fail(String code,T data){
        ResultData<T> resultData = ResultData.fail(code);
        resultData.setData(data);
        return resultData;
    }

    public static <T> ResultData<T> success(T data){
        ResultData<T> result = ResultData.builder(ReturnCodeEnum.RC200);
        result.setData(data);
        return result;
    }

}
