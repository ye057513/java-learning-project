package org.example.rest;

/**
 * 业务异常：业务逻辑出错时抛出，由全局异常处理器统一转成 Result
 *
 * TODO 清单：
 * 1. 继承 RuntimeException
 * 2. private final int code 字段，补 getCode()
 * 3. 构造 (int code, String message)：把 message 传给父类构造
 * 4. 构造 (String message)：默认 code=400
 */
public class BusinessException extends RuntimeException {
    // TODO: 在这里实现以上清单
    private final int code;
    public int getCode(){
        return code;
    }
    public BusinessException(int code,String message){
        super(message);
        this.code = code;
    }
    public BusinessException(String message){
        this(400, message);
    }
}
