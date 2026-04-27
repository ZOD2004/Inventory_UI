package com.example.exceptionutil;

public class InsufficientStockException extends RuntimeException{
    public InsufficientStockException(String msg){
        super(msg);
    }
}
