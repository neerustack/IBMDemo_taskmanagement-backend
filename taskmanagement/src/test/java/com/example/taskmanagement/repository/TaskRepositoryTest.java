package com.example.taskmanagement.repository;

import com.example.taskmanagement.dao.Task;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;


@DataJpaTest
class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Test
    void testSaveAndFindByDueDate() {
        Task t1 = new Task(null, "Repo Task 1", "Desc 1", LocalDate.now(), false);
        Task t2 = new Task(null, "Repo Task 2", "Desc 2", LocalDate.now().plusDays(1), false);

        taskRepository.save(t1);
        taskRepository.save(t2);

        List<Task> todayTasks = taskRepository.findByDueDate(LocalDate.now());
        assertEquals(1, todayTasks.size());
        assertEquals("Repo Task 1", todayTasks.get(0).getName());
    }

    @Test
    void testFindByCompleted() {
        Task t1 = new Task(null, "Incomplete", "Desc", LocalDate.now(), false);
        Task t2 = new Task(null, "Completed", "Desc", LocalDate.now(), true);

        taskRepository.save(t1);
        taskRepository.save(t2);

        List<Task> completedTasks = taskRepository.findByCompleted(true);

        assertEquals(1, completedTasks.size());
        assertEquals("Completed", completedTasks.get(0).getName());
    }
}