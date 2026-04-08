package com.example.demo.service;

import com.example.demo.entity.Project;
import com.example.demo.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    // Admin: Assign or Update a project
    public Project saveOrUpdateProject(Project project) {
        // Business Logic: If new project, set default status
        if (project.getId() == null) {
            project.setStatus("In Progress");
        }
        return projectRepository.save(project);
    }

    // Admin/Student: Get all projects
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    // Student: Get project by Group ID
    public List<Project> getProjectsByGroup(String groupId) {
        return projectRepository.findByGroupId(groupId);
    }
    
    // Admin: Delete a project assignment
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }
}