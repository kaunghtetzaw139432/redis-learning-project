package com.jts.redis_crud.exception;

public class OrderNotFoundException extends RuntimeException {
public OrderNotFoundException(String message){
    super(message);
}
}
