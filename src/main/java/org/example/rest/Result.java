package org.example.rest;
/**
 * 统一响应封装：所有接口统一返回 { code, message, data }
 * TODO 清单：
 * 1. 三个私有字段：int code、String message、T data，补 getter
 * 2. 静态方法 success(T data)：code=200、message="success"、带 data
 * 3. 静态方法 success()：无 data 的成功响应
 * 4. 静态方法 error(int code, String message)
 * 5. 静态方法 error(String message)：默认 code=400
 */
public class Result<T> {
    // TODO: 在这里实现以上清单
    private int code;
    private String message;
    private T data;
    public int getCode(){
        return code;
    }
    public String getMessage(){
        return message;
    }
    public T getData(){
        return data;
    }

    public Result( int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }
    public static <T> Result<T> success(T data){
        return new Result<>(200, "success", data);
    }
    public static <T> Result<T> success(){
        return new Result<>(200, "success", null);
    }
    public static <T> Result<T> error(int code, String message) {
        return new Result<>(code, message, null);
    }
    public static <T> Result<T> error(String message) {
        return new Result<>(400, message, null);
    }
}
