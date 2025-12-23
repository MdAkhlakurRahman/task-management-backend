package com.example.taskmanager.service;

import com.example.taskmanager.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TaskService {

    Task createTask(Task task);

    Task getTaskById(Long id);

    Page<Task> getAllTasks(Pageable pageable);

    Task updateTask(Long id, Task task);

    void deleteTask(Long id);
}
