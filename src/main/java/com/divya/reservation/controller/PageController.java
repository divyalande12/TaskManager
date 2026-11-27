
package com.divya.reservation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.divya.reservation.entity.Task;
import com.divya.reservation.service.TaskService;

@Controller
public class PageController {

    private final TaskService taskService;

    public PageController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Open Dashboard
    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        return "index";
    }

    // Search and Filter Tasks
    @GetMapping("/tasks/search")
    public String searchTasks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String priority,
            Model model) {

        if (title != null && title.isBlank()) {
            title = null;
        }

        if (status != null && status.isBlank()) {
            status = null;
        }

        if (priority != null && priority.isBlank()) {
            priority = null;
        }

        model.addAttribute("tasks",
                taskService.searchTasks(title, status, priority));

        model.addAttribute("title", title);
        model.addAttribute("status", status);
        model.addAttribute("priority", priority);

        return "index";
    }

    // Open Add Task Form
    @GetMapping("/tasks/new")
    public String showTaskForm(Model model) {
        model.addAttribute("task", new Task());
        return "task-form";
    }

    // Save New Task or Update Existing Task
    @PostMapping("/tasks/save")
    public String saveTask(@ModelAttribute("task") Task task) {

        if (task.getId() == null) {
            taskService.createTask(task);
        } else {
            taskService.updateTask(task.getId(), task);
        }

        return "redirect:/";
    }

    // Open Edit Task Form
    @GetMapping("/tasks/edit/{id}")
    public String editTask(@PathVariable Long id, Model model) {
        model.addAttribute("task", taskService.getTaskById(id));
        return "task-form";
    }

    // Delete Task
    @GetMapping("/tasks/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/";
    }
}
