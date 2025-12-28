package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Project;
import com.examly.springapp.repository.ProjectRepo;

import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepo repo;

    public Project addProject(Project p) { return repo.save(p); }

    public List<Project> getAllProjects() { return repo.findAll(); }

    public Project getProjectById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Project updateProject(int id, Project p) {
        p.setProjectId(id);
        return repo.save(p);
    }

    public List<Project> getProjectsByStatus(String status) {
        return repo.findByStatus(status);
    }
}
