package com.todo.todo.Controller;

import com.todo.todo.Model.Todo;
import com.todo.todo.Service.TodoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    // SHOW ALL TASKS
    @GetMapping("/")
    public String showTodos(Model model) {
        model.addAttribute("todos", service.getAll());
        model.addAttribute("todo", new Todo());
        return "index";
    }

    // ADD TASK
    @PostMapping("/save")
    public String save(@ModelAttribute Todo todo) {
        service.save(todo);
        return "redirect:/";
    }

    // MARK DONE / PENDING
    @GetMapping("/toggle/{id}")
    public String toggle(@PathVariable Long id) {
        service.toggleStatus(id);
        return "redirect:/";
    }

    // DELETE TASK
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }
}
