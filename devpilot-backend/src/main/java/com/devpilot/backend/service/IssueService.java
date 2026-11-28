
package com.devpilot.backend.service;

import com.devpilot.backend.issue.Issue;
import com.devpilot.backend.issue.IssueRequest;
import com.devpilot.backend.project.Project;
import com.devpilot.backend.repository.IssueRepository;
import com.devpilot.backend.repository.ProjectRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.devpilot.backend.issue.IssueResponse;

import java.util.List;
import java.util.Locale;

@Service
public class IssueService {

    private final IssueRepository issueRepository;
    private final ProjectRepository projectRepository;

    public IssueService(
            IssueRepository issueRepository,
            ProjectRepository projectRepository
    ) {
        this.issueRepository = issueRepository;
        this.projectRepository = projectRepository;
    }

    private IssueResponse toResponse(Issue issue) {
        return new IssueResponse(
                issue.getId(),
                issue.getTitle(),
                issue.getDescription(),
                issue.getPriority(),
                issue.getStatus(),
                issue.getProject().getId(),
                issue.getProject().getName(),
                issue.getCreatedAt()
        );
    }

    @Transactional

    public IssueResponse  createIssue(IssueRequest request) {
        Project project = projectRepository.findById(request.projectId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Project not found with id: " + request.projectId()
                ));

        checkDuplicateIssue(
                request.projectId(),
                request.title(),
                null
        );

        Issue issue = new Issue();
        issue.setTitle(request.title().trim());
        issue.setDescription(request.description());
        issue.setPriority(normalize(
                request.priority(), "MEDIUM",
                List.of("LOW", "MEDIUM", "HIGH", "CRITICAL")
        ));
        issue.setStatus(normalize(
                request.status(), "OPEN",
                List.of("OPEN", "IN_PROGRESS", "RESOLVED", "CLOSED")
        ));
        issue.setProject(project);

        Issue saved = issueRepository.save(issue);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<IssueResponse> getAllIssues() {
        return issueRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }


    @Transactional(readOnly = true)
    public IssueResponse getIssueById(Long id) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Issue not found with id: " + id
                ));

        return toResponse(issue);
    }

    @Transactional(readOnly = true)
    public List<IssueResponse> getIssuesByProject(Long projectId) {
        if (!projectRepository.existsById(projectId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Project not found with id: " + projectId
            );
        }

        return issueRepository.findByProject_Id(projectId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public IssueResponse updateIssue(Long id, IssueRequest request) {
        Issue existing = issueRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Issue not found with id: " + id
                ));

        Project project = projectRepository.findById(request.projectId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Project not found with id: " + request.projectId()
                ));

        checkDuplicateIssue(
                request.projectId(),
                request.title(),
                id
        );

        existing.setTitle(request.title().trim());
        existing.setDescription(request.description());
        existing.setPriority(normalize(
                request.priority(), "MEDIUM",
                List.of("LOW", "MEDIUM", "HIGH", "CRITICAL")
        ));
        existing.setStatus(normalize(
                request.status(), "OPEN",
                List.of("OPEN", "IN_PROGRESS", "RESOLVED", "CLOSED")
        ));
        existing.setProject(project);

        Issue saved = issueRepository.save(existing);
        return toResponse(saved);
    }

    @Transactional
    public void deleteIssue(Long id) {
        Issue existing = issueRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Issue not found with id: " + id
                ));

        issueRepository.delete(existing);
    }

    private String normalize(
            String value,
            String defaultValue,
            List<String> allowedValues
    ) {
        if (value == null || value.isBlank()) {
            return defaultValue;
        }

        String normalized = value.trim().toUpperCase(Locale.ROOT);

        if (!allowedValues.contains(normalized)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid value: " + value
                            + ". Allowed values: " + allowedValues
            );
        }

        return normalized;
    }


    private void checkDuplicateIssue(
            Long projectId,
            String title,
            Long currentIssueId
    ) {
        String normalizedTitle = title.trim();

        boolean duplicate;

        if (currentIssueId == null) {
            duplicate = issueRepository.existsByProject_IdAndTitleIgnoreCase(
                    projectId,
                    normalizedTitle
            );
        } else {
            duplicate = issueRepository
                    .existsByProject_IdAndTitleIgnoreCaseAndIdNot(
                            projectId,
                            normalizedTitle,
                            currentIssueId
                    );
        }

        if (duplicate) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Issue already exists with title: " + normalizedTitle
            );
        }
    }

}
