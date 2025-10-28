package com.example.todoApp.TodoRepository;

import com.example.todoApp.model.Todo;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TodoRepository extends MongoRepository<Todo, String> {
    List<Todo> findByCompleted(boolean completed);
}
