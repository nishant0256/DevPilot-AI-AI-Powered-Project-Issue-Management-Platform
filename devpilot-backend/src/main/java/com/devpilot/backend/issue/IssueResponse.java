
package com.devpilot.backend.issue;

import java.time.LocalDateTime;

public record IssueResponse(
        Long id,
        String title,
        String description,
        String priority,
        String status,
        Long projectId,
        String projectName,
        LocalDateTime createdAt
) {
}
