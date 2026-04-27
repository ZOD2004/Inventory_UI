package com.example.exceptionutil;

public class WarehouseNotFoundException extends RuntimeException{
    public WarehouseNotFoundException(String msg){
        super(msg);
    }
}
