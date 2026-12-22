package com.learning.spring.controller;


import com.learning.spring.model.Todo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/todo")
public class HelloController {

    //GET , PUT , POST , DELETE
    List<Todo> todoList = new ArrayList<>();

    @PostMapping
    @Operation(summary = "Hello this is my todo apu very coomplex")
    public ResponseEntity<List<Todo>> createTodo(@RequestBody Todo todo){
        todoList.add(todo);
        return ResponseEntity.ok(todoList);
    }

    @GetMapping
    public List<Todo> getAllTodo(){
        return todoList;
    }


}
