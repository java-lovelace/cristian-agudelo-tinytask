package com.example.demo.exception;


// en este validación personalizada extiendo de la clase RuntimeExcepción
// r
public class InvalidTodoException extends RuntimeException{
    public InvalidTodoException(String  message){
        super(message);
    }
    // Aquí creo el método para utilizarlo luego en service, donde va a recibir un mensaje de error

}
