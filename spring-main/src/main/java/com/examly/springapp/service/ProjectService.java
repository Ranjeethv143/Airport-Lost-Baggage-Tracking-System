package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Project;
import com.examly.springapp.repository.ProjectRepo;

@Service
public class ProjectService {
    @Autowired
    private ProjectRepo projectRepo;

    public Project addProject(Project project){
          return projectRepo.save(project);
    }
    public List<Project> getAllProjects(){
        return projectRepo.findAll();
    }
    public Project getProjectById(long id){
        return projectRepo.findById(id).orElseThrow();
    }
    public Project updateProject(long id,Project updatedProject){
        Project existingProject=projectRepo.findById(id).orElseThrow();
        existingProject.setProjectName(updatedProject.getProjectName());
        existingProject.setDescription(updatedProject.getDescription());
        existingProject.setStatus(updatedProject.getStatus());
        return projectRepo.save(existingProject);
    }
    public List<Project> getProjectByStatus(String status){
       return projectRepo.findByStatus(status);
    }
}
