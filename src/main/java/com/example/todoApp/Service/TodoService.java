package com.example.todoApp.Service;

import com.example.todoApp.TodoRepository.TodoRepository;
import com.example.todoApp.model.Todo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {
    private final TodoRepository repo;
    public TodoService(TodoRepository repo){
        this.repo = repo;
    }
    public List<Todo> findAll(){
        return repo.findAll();
    }
    public Optional<Todo> findbyId(String id){
        return repo.findById(id);
    }
    public Todo save(Todo todo){
        return repo.save(todo);
    }
    public void deleteById(String id){
         repo.deleteById(id);
    }
    public List<Todo> findByCompleted(boolean completed){
        return repo.findByCompleted(completed);
    }
}
