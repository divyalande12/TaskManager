
package com.divya.reservation.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.divya.reservation.entity.Task;
import com.divya.reservation.repository.TaskRepository;
import com.divya.reservation.exception.ResourceNotFoundException;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    // Constructor Injection
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Create Task
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // Get All Tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Get Task By ID
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                    "Task not found with ID: " + id));
    }

    // Update Task
    public Task updateTask(Long id, Task updatedTask) {

        Task existingTask = getTaskById(id);

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setStatus(updatedTask.getStatus());
        existingTask.setPriority(updatedTask.getPriority());
        existingTask.setDueDate(updatedTask.getDueDate());

        return taskRepository.save(existingTask);
    }

    // Delete Task
    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
    }

    // Search and Filter Tasks
    public List<Task> searchTasks(
            String title,
            String status,
            String priority) {

        return taskRepository.searchTasks(
                title, status, priority);
    }
}
