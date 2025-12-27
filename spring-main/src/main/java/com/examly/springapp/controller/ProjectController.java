package com.examly.springapp.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Project;
import com.examly.springapp.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    @Autowired
    private ProjectService projectService;
    @PostMapping
    public ResponseEntity<Project> addProject(@RequestBody Project project){
        Project newProject=projectService.addProject(project);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProject);
    }
    @GetMapping
    public List<Project> getAllProjects(){
        return projectService.getAllProjects();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable long id){
        Project nProject=projectService.getProjectById(id);
        return ResponseEntity.ok(nProject);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable long id,@RequestBody Project project){
        Project updatedProject=projectService.updateProject(id, project);
        return ResponseEntity.ok(updatedProject);
    }
    @GetMapping("/status/{status}")
    public ResponseEntity<?> getProjectByStatus(@PathVariable String status){
        List<Project> list=projectService.getProjectByStatus(status);
        if(list.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No projects found with status: "+status);
        }
        return ResponseEntity.ok(list);
    }
}
