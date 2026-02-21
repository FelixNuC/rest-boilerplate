package com.apiexample.rest_boilerplate.service;

import com.apiexample.rest_boilerplate.model.Task;
import com.apiexample.rest_boilerplate.repository.TaskRepository;

import org.hibernate.ResourceClosedException;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task createTask(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        Task task = new Task(title);

        return repository.save(task);
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Task getTaskById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceClosedException("Task not found: " + id));
    }

public void deleteTaskById(Long id) {

    Task task = repository.findById(id)
            .orElseThrow(() ->
                    new ResolutionException("Task not found: " + id)
            );

    repository.delete(task);
}


}