package com.todoapp.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "todos")
public class Todo {
    @Id
    private int id; 
    private String title;
    private boolean status;
}