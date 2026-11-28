
package com.devpilot.backend.service;

import com.devpilot.backend.project.Project;
import com.devpilot.backend.project.ProjectRequest;
import com.devpilot.backend.repository.ProjectRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.devpilot.backend.repository.IssueRepository;
import java.util.List;
import java.util.Locale;

@Service
public class ProjectService {

    private final IssueRepository issueRepository;
    private final ProjectRepository projectRepository;

    public ProjectService(
            ProjectRepository projectRepository,
            IssueRepository issueRepository
    ) {
        this.projectRepository = projectRepository;
        this.issueRepository = issueRepository;
    }

    @Transactional
    public Project createProject(ProjectRequest request) {

        String projectName = request.name().trim();

        if (projectRepository.existsByNameIgnoreCase(projectName)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Project already exists with name: " + projectName
            );
        }

        Project project = new Project();

        project.setName(projectName);
        project.setDescription(request.description());
        project.setStatus(request.status().trim().toUpperCase(Locale.ROOT));

        return projectRepository.save(project);
    }


    @Transactional(readOnly = true)
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Project not found with id: " + id
                        ));
    }

    @Transactional
    public Project updateProject(Long id, ProjectRequest request) {

        Project existing = getProjectById(id);

        String projectName = request.name().trim();

        if (projectRepository.existsByNameIgnoreCaseAndIdNot(projectName, id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Another project already exists with name: " + projectName
            );
        }

        existing.setName(projectName);
        existing.setDescription(request.description());
        existing.setStatus(request.status().trim().toUpperCase(Locale.ROOT));

        return projectRepository.save(existing);
    }

    @Transactional
    public void deleteProject(Long id) {

        Project existing = getProjectById(id);

        boolean hasIssues = issueRepository.existsByProject_Id(id);

        if (hasIssues) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot delete project because it contains issues. "
                            + "Please resolve or delete its issues first."
            );
        }

        projectRepository.delete(existing);
    }

    public Page<Project> getProjects(Pageable pageable) {
        return projectRepository.findAll(pageable);
    }

    public Page<Project> searchProjects(
            String name,
            String status,
            Pageable pageable
    ) {
        boolean hasName = name != null && !name.isBlank();
        boolean hasStatus = status != null && !status.isBlank();

        if (hasName && hasStatus) {
            return projectRepository
                    .findByNameContainingIgnoreCaseAndStatusIgnoreCase(
                            name.trim(),
                            status.trim(),
                            pageable
                    );
        }

        if (hasName) {
            return projectRepository.findByNameContainingIgnoreCase(
                    name.trim(),
                    pageable
            );
        }

        if (hasStatus) {
            return projectRepository.findByStatusIgnoreCase(
                    status.trim(),
                    pageable
            );
        }

        return projectRepository.findAll(pageable);
    }


}
