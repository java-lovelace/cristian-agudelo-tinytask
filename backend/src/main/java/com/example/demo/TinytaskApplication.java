package com.example.demo;

import com.example.demo.controller.TodoController;
import com.example.demo.model.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TinytaskApplication {

    public static void main(String[] args) {
        SpringApplication.run(TinytaskApplication.class, args);

    }

}
