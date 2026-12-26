package com.example.java_spring_boot_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseDto {
    public ResponseDto(Object result, String message, long total, Boolean success, PageDto page){
        this.result = result;
        this.message = message;
        this.total = total;
        this.success = success;
        this.page = page;
    }
    private Object result;
    private String message;
    private long total;
    private Boolean success;
    private PageDto page;
}
