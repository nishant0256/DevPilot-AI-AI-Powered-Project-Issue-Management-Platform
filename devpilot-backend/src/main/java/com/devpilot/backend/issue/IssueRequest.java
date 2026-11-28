
package com.devpilot.backend.issue;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record IssueRequest(

        @NotBlank(message = "Issue title is required")
        @Size(max = 200, message = "Title cannot exceed 200 characters")
        String title,

        @Size(max = 2000, message = "Description cannot exceed 2000 characters")
        String description,

        @Size(max = 30)
        String priority,

        @Size(max = 30)
        String status,

        @NotNull(message = "Project ID is required")
        Long projectId

) {
}
