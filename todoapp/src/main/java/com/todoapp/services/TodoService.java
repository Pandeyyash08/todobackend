package com.todoapp.services;

import com.todoapp.model.Todo;
import com.todoapp.repository.TodoRepository; // This must match the package above
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
...

@Service
public class TodoService {
    @Autowired
    private TodoRepository repository;

    public Todo createTodo(Todo todo) { return repository.save(todo); }
    public List<Todo> getAll() { return repository.findAll(); }
    public Todo getTask(int id) { return repository.findById(id).orElse(null); }
    
    public Todo updateTask(int id, Todo details) {
        Todo existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setTitle(details.getTitle());
            existing.setStatus(details.isStatus());
            return repository.save(existing);
        }
        return null;
    }

    public void deleteTask(int id) { repository.deleteById(id); }
}