package com.apiexample.rest_boilerplate.controller;

import com.apiexample.rest_boilerplate.dto.CreateTaskRequest;
import com.apiexample.rest_boilerplate.dto.TaskResponse;
import com.apiexample.rest_boilerplate.model.Task;
import com.apiexample.rest_boilerplate.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @Valid @RequestBody CreateTaskRequest request
    ) {

        Task task = service.createTask(request.getTitle());

        TaskResponse response = new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.isCompleted()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }




@GetMapping
public ResponseEntity<List<TaskResponse>> getAllTasks() {

    List<TaskResponse> response = service.getAllTasks()

            .stream()
            .map(task -> new TaskResponse(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted()
            ))
            .toList();

    return ResponseEntity.ok(response);
}
@GetMapping("/{id}")
public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long id) {

    Task task = service.getTaskById(id);

    TaskResponse response = new TaskResponse(
            task.getId(),
            task.getTitle(),
            task.isCompleted()
    );

    return ResponseEntity.ok(response);
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteTaskById(@PathVariable Long id) {

    service.deleteTaskById(id);

    return ResponseEntity.noContent().build();
}

}


