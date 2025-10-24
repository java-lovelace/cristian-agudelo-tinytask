package com.example.demo.service;

import com.example.demo.exception.InvalidTodoException;
import com.example.demo.exception.NotFoundTodoExcepcion;
import com.example.demo.model.Todo;
import com.example.demo.repository.InMemoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


// Aqui lo que voy hacer es que en service voy a llamar los métodos de excepciones que tengo
// en mi carpeta de excepciones y agrego un par de validaciones necesarias
@Service
public class TodoService {
    @Autowired
    private InMemoryRepository todoRepo;

    public List<Todo> getAllTodos(){
            return todoRepo.findAll();
    }

    public Optional<Todo> findById(Long id){
        if(id == null){
            throw new InvalidTodoException("Error! The id cannot be null");
        }
       return todoRepo.findById(id);
    }




    public Todo CreateTodo(Todo todo){
        todo.setDone(false); // por defecto tendra
        return todoRepo.save(todo);
    }

    public void deleteById(Long id ){
        Optional<Todo> todo = todoRepo.findById(id);
        if(todo.isEmpty()){
            throw new NotFoundTodoExcepcion("Error! Todo with id " + id + "Not found ");
        }
        todoRepo.deleteById(id);
        }


    public void ToggleTodo(Long id){
        if(!todoRepo.toggleDone(id)){
            throw new NotFoundTodoExcepcion("Error! Todo with id " + id + "Not found");
        }
        }


    @ExceptionHandler(InvalidTodoException.class)
    public ResponseEntity<Map<String, String>> handleInvalidTodoException(InvalidTodoException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NotFoundTodoExcepcion.class)
    public ResponseEntity<Map<String, String>> handleTodoNotFoundException(NotFoundTodoExcepcion ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }


}
