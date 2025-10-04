package com.api.util;

import cn.hutool.http.HttpStatus;
import com.api.entity.ResponseResult;

public class ResponseResultUtil {

    private static <T> ResponseResult<T> ok(Integer code, String message, T data) {
        return new ResponseResult<>(code, message, data);
    }

    public static <T> ResponseResult<T> ok() {
        return ok(HttpStatus.HTTP_OK, "OK", null);
    }

    public static <T> ResponseResult<T> ok(T data) {
        return ok(HttpStatus.HTTP_OK, "OK", data);
    }

    public static <T> ResponseResult<T> error() {
        return ok(HttpStatus.HTTP_INTERNAL_ERROR, "ERROR", null);
    }
}
