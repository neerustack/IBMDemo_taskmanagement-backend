package com.example.taskmanagement.service;

import java.time.LocalDate;
import java.util.List;

import com.example.taskmanagement.dao.Task;

public interface TaskService {
    Task createTask(Task task);
    Task getTaskById(Long id);
    List<Task> getAllTasks();
    Task updateTask(Long id, Task task);
    void deleteTask(Long id);
    List<Task> getTasksByDueDate(LocalDate date);
    List<Task> getCompletedTasks();
}