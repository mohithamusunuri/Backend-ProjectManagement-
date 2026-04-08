package com.example.demo.repository;

import com.example.demo.entity.Project; // Ensure this import is correct
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    // This matches the class name 'Project' in your entity folder
    List<Project> findByGroupId(String groupId);
}