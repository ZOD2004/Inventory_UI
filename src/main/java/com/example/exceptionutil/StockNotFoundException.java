package com.example.exceptionutil;

public class StockNotFoundException extends RuntimeException{
    public StockNotFoundException(String msg){
        super(msg);
    }
}
