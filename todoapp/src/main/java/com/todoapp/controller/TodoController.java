package com.todoapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.todoapp.model.Todo;
import com.todoapp.services.TodoService;

@RestController
@RequestMapping("/api")
public class TodoController {
    @Autowired
    private TodoService service;

    @PostMapping("/createtodo")
    public Todo create(@RequestBody Todo todo) { return service.createTodo(todo); }

    @GetMapping("/getall")
    public List<Todo> getAll() { return service.getAll(); }

    @GetMapping("/gettask/{id}")
    public Todo getTask(@PathVariable int id) { return service.getTask(id); }

    @PutMapping("/updatetask/{id}")
    public Todo update(@PathVariable int id, @RequestBody Todo todo) {
        return service.updateTask(id, todo);
    }

    @DeleteMapping("/deletetasks/{id}")
    public String delete(@PathVariable int id) {
        service.deleteTask(id);
        return "Deleted successfully";
    }
}