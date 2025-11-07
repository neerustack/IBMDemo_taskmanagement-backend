package com.example.taskmanagement.dao;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Task entity representing task details")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique ID for each task")
    private Long id;

    @NotBlank(message = "Task name should not be blank")
    @Schema(description = "Name of the task")
    private String name;

    @Schema(description = "Task description")
    private String description;

    private LocalDate dueDate;

    private boolean completed = false;
}