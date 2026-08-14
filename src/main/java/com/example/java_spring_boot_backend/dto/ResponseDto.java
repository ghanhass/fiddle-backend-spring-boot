package com.example.java_spring_boot_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseDto {
    public ResponseDto(Object result, String message, Integer total, Boolean success){
        this.result = result;
        this.message = message;
        this.total = total;
        this.success = success;
    }
    private Object result;
    private String message;
    private Integer total;
    private Boolean success;
}
