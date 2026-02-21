package com.apiexample.rest_boilerplate.service;

import com.apiexample.rest_boilerplate.model.Task;
import com.apiexample.rest_boilerplate.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task createTask(String title) {

        // Aquí estamos handleando lógica
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }

        Task task = new Task(title);

        return repository.save(task);
    }


public List<Task> getAllTasks() {
    return repository.findAll();
}

    
}