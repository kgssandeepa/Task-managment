package com.demo.task_management.service;

import com.demo.task_management.dto.TaskAssignDTO;
import com.demo.task_management.dto.TaskDTO;

import java.util.List;

public interface TaskService {

    TaskDTO createTask(TaskDTO taskDTO);

    TaskDTO createTaskForProject(Long projectId, TaskAssignDTO taskDTO);

    List<TaskDTO> getAllTasks();

    List<TaskDTO> getTasksByProjectId(Long projectId);

    TaskDTO getTaskById(Long id);

    TaskDTO updateTask(Long id, TaskDTO taskDTO);

    void deleteTask(Long id);
}
