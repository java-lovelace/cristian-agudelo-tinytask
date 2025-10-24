package com.example.demo.exception;

public class NotFoundTodoExcepcion extends RuntimeException{
    public NotFoundTodoExcepcion(String message){
        super(message);
    }
}
