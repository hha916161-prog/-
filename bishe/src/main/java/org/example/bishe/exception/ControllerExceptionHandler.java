package org.example.bishe.exception;

import cn.dev33.satoken.exception.NotLoginException;
import org.example.bishe.response.R;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(Exception.class)//拦截所有异常
    public R handleException(Exception e){
        return R.fail(e.getMessage());
    }
    @ExceptionHandler(BussinessException.class)//
    public R handleBussinessException(BussinessException e){
        return R.fail(e.getCode(), e.getMessage());
    }
    @ExceptionHandler(NotLoginException.class)
    public R handleNotLoginException(NotLoginException e){
        return R.fail(e.getCode(), e.getMessage());
    }

}
