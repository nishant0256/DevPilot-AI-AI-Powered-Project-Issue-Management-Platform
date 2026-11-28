
package com.devpilot.backend.issue;

import com.devpilot.backend.service.IssueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;



import java.util.List;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public IssueResponse createIssue(
            @Valid @RequestBody IssueRequest request
    ) {
        return issueService.createIssue(request);
    }

    @GetMapping
    public List<IssueResponse> getAllIssues() {
        return issueService.getAllIssues();
    }

    @GetMapping("/{id}")
    public IssueResponse getIssueById(@PathVariable Long id) {
        return issueService.getIssueById(id);
    }

    @GetMapping("/project/{projectId}")
    public List<IssueResponse> getIssuesByProject(
            @PathVariable Long projectId
    ) {
        return issueService.getIssuesByProject(projectId);
    }

    @PutMapping("/{id}")
    public IssueResponse updateIssue(
            @PathVariable Long id,
            @Valid @RequestBody IssueRequest request
    ) {
        return issueService.updateIssue(id, request);
    }
    

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteIssue(@PathVariable Long id) {
        issueService.deleteIssue(id);
    }
}
