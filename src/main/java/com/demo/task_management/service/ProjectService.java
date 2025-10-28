package com.demo.task_management.service;

import com.demo.task_management.dto.ProjectDTO;

import java.util.List;

public interface ProjectService {

    ProjectDTO createProject(ProjectDTO projectDTO);

    List<ProjectDTO> getAllProjects();

    ProjectDTO getProjectById(Long id);

    ProjectDTO updateProject(Long id, ProjectDTO projectDTO);

    void deleteProject(Long id);

    void assignTaskToProject(Long projectId, Long taskId);

    void removeTaskFromProject(Long projectId, Long taskId);
}
