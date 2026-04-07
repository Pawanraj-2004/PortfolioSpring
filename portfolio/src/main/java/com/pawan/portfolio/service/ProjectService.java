package com.pawan.portfolio.service;

import com.pawan.portfolio.model.Project;
import com.pawan.portfolio.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository repository;

    public ProjectService(ProjectRepository repository) {
        this.repository = repository;
    }

    public Project save(Project project) {
        return repository.save(project);
    }

    public List<Project> getAll() {
        return repository.findAll();
    }

    public Project update(Long id, Project updatedProject) {
        Project existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        existing.setTitle(updatedProject.getTitle());
        existing.setDescription(updatedProject.getDescription());
        existing.setTechStack(updatedProject.getTechStack());
        existing.setGithubLink(updatedProject.getGithubLink());
        existing.setLiveLink(updatedProject.getLiveLink());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}