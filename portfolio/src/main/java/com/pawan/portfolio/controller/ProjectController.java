package com.pawan.portfolio.controller;

import com.pawan.portfolio.model.Project;
import com.pawan.portfolio.service.ProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "http://localhost:3000")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public Project createProject(@RequestBody Project project) {
        return service.save(project);
    }

    // READ
    @GetMapping
    public List<Project> getAllProjects() {
        return service.getAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Project updateProject(@PathVariable Long id, @RequestBody Project project) {
        return service.update(id, project);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable Long id) {
        service.delete(id);
        return "Project deleted successfully";
    }
}