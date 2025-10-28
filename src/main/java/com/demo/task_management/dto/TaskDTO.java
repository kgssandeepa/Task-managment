package com.demo.task_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskDTO {

    private Long id;

    @NotBlank(message = "Task description is required")
    private String description;

    @NotNull(message = "Project ID is required")
    private Long projectId;

    private String projectName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
