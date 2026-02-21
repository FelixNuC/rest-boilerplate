package com.apiexample.rest_boilerplate.repository;

import com.apiexample.rest_boilerplate.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}