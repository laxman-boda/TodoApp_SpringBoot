package com.example.todoApp.TodoController;

import com.example.todoApp.Service.TodoService;
import com.example.todoApp.model.Todo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "http://localhost:3000")
public class TodoController {
    private final TodoService todoService;

    public TodoController(TodoService todoService){
        this.todoService = todoService;
    }
    @GetMapping
    public List<Todo> getAll(){
        return todoService.findAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Todo> getById(@PathVariable String id){
        return todoService.findbyId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public Todo create(@RequestBody Todo todo){
        return todoService.save(todo);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Todo> update(@PathVariable String id, @RequestBody Todo todo){
        return todoService.findbyId(id)
                .map(existing -> {
                    existing.setTitle(todo.getTitle());
                    existing.setDescription(todo.getDescription());
                    existing.setCompleted(todo.isCompleted());
                    return ResponseEntity.ok(todoService.save(existing));
                }).orElse((ResponseEntity.notFound().build()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable String id){
        todoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
