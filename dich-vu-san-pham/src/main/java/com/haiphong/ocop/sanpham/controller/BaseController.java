package com.haiphong.ocop.sanpham.controller;

import com.haiphong.ocop.sanpham.dto.response.BaseResponse;
import org.springframework.http.ResponseEntity;

public abstract class BaseController {
    protected <T> ResponseEntity<BaseResponse<T>> success(T data) {
        return success(data, "Success");
    }

    protected <T> ResponseEntity<BaseResponse<T>> success(T data, String message) {
        return ResponseEntity.ok(BaseResponse.<T>builder()
                .status(200)
                .message(message)
                .data(data)
                .build());
    }
}
