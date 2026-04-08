package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "projects")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String groupId;
    private String projectTitle;
    private String leadStudent;
    private String status;
    private String repoUrl;
    private Integer grade;
    private String feedback;

    public Project() {}

    // Getters
    public Long getId() { 
    	return id; 
    	}
    public String getGroupId() { 
    	return groupId; 
    	}
    public String getProjectTitle() { 
    	return projectTitle; 
    	}
    public String getLeadStudent() { 
    	return leadStudent; 
    	}
    public String getStatus() { 
    	return status; 
    	}
    public String getRepoUrl() {
    	return repoUrl; 
    	}
    public Integer getGrade() { 
    	return grade; 
    	}
    public String getFeedback() {
    	return feedback; 
    	}

    // Setters
    public void setId(Long id) { 
    	this.id = id;
    	}
    public void setGroupId(String groupId) { 
    	this.groupId = groupId; 
    	}
    public void setProjectTitle(String projectTitle) { 
    	this.projectTitle = projectTitle; 
    	}
    public void setLeadStudent(String leadStudent) { 
    	this.leadStudent = leadStudent; 
    	}
    public void setStatus(String status) {
    	this.status = status; 
    	}
    public void setRepoUrl(String repoUrl) { 
    	this.repoUrl = repoUrl; 
    	}
    public void setGrade(Integer grade) { 
    	this.grade = grade; 
    	}
    public void setFeedback(String feedback) { 
    	this.feedback = feedback; 
    	}
}