package com.example.demo.repository;

import com.example.demo.model.Todo;

import java.util.List;
import java.util.Optional;

public interface TodoRepository {
    List<Todo> findAll();
    Todo save(Todo todo);
    Optional<Todo> findById(Long id);
    void deleteById(Long id);
    boolean toggleDone(Long id);
} 