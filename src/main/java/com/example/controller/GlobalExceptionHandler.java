package com.example.controller;

import com.example.exceptionutil.ErrorDetails;
import com.example.exceptionutil.StockNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler extends Exception{

    @ExceptionHandler(StockNotFoundException.class)
    public ResponseEntity<ErrorDetails> StockNotFoundException(StockNotFoundException ex, WebRequest request){
        ErrorDetails errorDetails = new ErrorDetails(ex.getMessage(), request.getDescription(true), LocalDateTime.now() );
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }
}
