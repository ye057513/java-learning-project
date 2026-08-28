package org.example.rest;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器：拦截所有 Controller 抛出的异常，统一转成 Result
 *
 * TODO 清单：
 * 1. 类上加 @RestControllerAdvice
 * 2. 处理 BusinessException → Result.error(e.getCode(), e.getMessage())
 * 3. 处理 MethodArgumentNotValidException → 取第一条校验错误，Result.error(400, msg)，HTTP 400
 * 4. 处理 Exception（兜底）→ Result.error(500, ...)，HTTP 500
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    // TODO: 在这里实现以上清单
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusiness(BusinessException e){
        return Result.error(e.getCode(), e.getMessage());
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handleValidation(MethodArgumentNotValidException e){
        String msg=e.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        return Result.error(400,msg);
    }
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<Void> handleOther(Exception e){
        return Result.error(500,"服务器内部错误: " + e.getMessage());
    }
}
