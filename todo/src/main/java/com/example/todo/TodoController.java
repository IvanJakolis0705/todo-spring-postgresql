package com.example.todo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TodoController {

    private final TodoRepository repository;

    public TodoController(TodoRepository repository) {
        this.repository = repository;
    }

    // Show the main page with all tasks
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("todos", repository.findAll());
        return "index";
    }

    // Add a new task
    @PostMapping("/add")
    public String addTodo(@RequestParam String title) {
        if (!title.trim().isEmpty()) {
            Todo todo = new Todo();
            todo.setTitle(title);
            repository.save(todo);
        }
        return "redirect:/";
    }

    // Mark a task as completed or uncompleted
    @PostMapping("/toggle/{id}")
    public String toggleTodo(@PathVariable Long id) {
        repository.findById(id).ifPresent(todo -> {
            todo.setCompleted(!todo.isCompleted());
            repository.save(todo);
        });
        return "redirect:/";
    }

    // Delete a task
    @PostMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}
