package com.example.taskmanagement.service;

import com.example.taskmanagement.ServiceImpl.TaskServiceImpl;
import com.example.taskmanagement.dao.Task;
import com.example.taskmanagement.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImpl taskService;

    @Test
    void testCreateTask() {
        Task task = new Task(null, "Write tests", "Add JUnit for service", LocalDate.now(), false);
        Task savedTask = new Task(1L, "Write tests", "Add JUnit for service", LocalDate.now(), false);

        when(taskRepository.save(task)).thenReturn(savedTask);

        Task result = taskService.createTask(task);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(taskRepository, times(1)).save(task);
    }

    @Test
    void testGetTaskById() {
        Task task = new Task(1L, "Write tests", "Add JUnit for service", LocalDate.now(), false);
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        Task result = taskService.getTaskById(1L);

        assertEquals("Write tests", result.getName());
        verify(taskRepository, times(1)).findById(1L);
    }

    @Test
    void testGetAllTasks() {
        List<Task> tasks = List.of(
                new Task(1L, "Task A", "Desc A", LocalDate.now(), false),
                new Task(2L, "Task B", "Desc B", LocalDate.now(), true)
        );

        when(taskRepository.findAll()).thenReturn(tasks);

        List<Task> result = taskService.getAllTasks();

        assertEquals(2, result.size());
        verify(taskRepository, times(1)).findAll();
    }

    @Test
    void testDeleteTask() {
        doNothing().when(taskRepository).deleteById(1L);

        taskService.deleteTask(1L);

        verify(taskRepository, times(1)).deleteById(1L);
    }
}