package com.example.tienda.exception;

import java.time.LocalDateTime;

public class ApiError {
    public LocalDateTime timestamp = LocalDateTime.now();
    public int status;
    public String error;
    public String message;

    public ApiError(int status, String error, String message){
        this.status = status; this.error = error; this.message = message;
    }
}
