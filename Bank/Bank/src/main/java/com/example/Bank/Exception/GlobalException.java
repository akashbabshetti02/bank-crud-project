package com.example.Bank.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(BankUserNotFoundException.class)
    public ResponseEntity<Map<String,Object>>handleBankUserNotFoundException(BankUserNotFoundException exception){
        Map<String,Object> errorResponce=new HashMap<>();
        errorResponce.put("timestamp", LocalDateTime.now());
        errorResponce.put("status", HttpStatus.NOT_FOUND.value());
        errorResponce.put("error","User not found");
        errorResponce.put("message",exception.getMessage());
        return new ResponseEntity<>(errorResponce,HttpStatus.NOT_FOUND);
    }
}
