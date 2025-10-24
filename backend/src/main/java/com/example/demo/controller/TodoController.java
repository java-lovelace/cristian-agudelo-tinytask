package com.example.demo.controller;

import com.example.demo.model.Todo;
import com.example.demo.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/todos")
public class TodoController {

    @Autowired
    private TodoService todoService;

    @GetMapping
    public List<Todo> getAllTodos(){
        return todoService.getAllTodos();
    }

    @GetMapping("/{id}")
    public Optional<Todo> findById(@PathVariable Long id){
        return todoService.findById(id);
    }



    @PostMapping
    public Todo createTodo(@Valid  @RequestBody Todo todo){
        return todoService.CreateTodo(todo);
    }

    @PutMapping("/{id}/toggle")
    public ResponseEntity<Void> toggleTodo(@PathVariable Long id){
        todoService.ToggleTodo(id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id){
        todoService.deleteById(id);
        return ResponseEntity.ok().build();
    }




}


