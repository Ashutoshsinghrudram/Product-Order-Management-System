package com.boot.managementsystem.exception;

public class InsufficientInventoryException extends RuntimeException{
    public InsufficientInventoryException(String msg){
        super(msg);
    }
}
