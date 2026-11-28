
package com.devpilot.backend.project;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ProjectRequest(

        @NotBlank(message = "Project name is required")
        @Size(max = 150, message = "Name must be at most 150 characters")
        String name,

        @Size(max = 1000,
                message = "Description must be at most 1000 characters")
        String description,

        @NotBlank(message = "Project status is required")
        @Pattern(
                regexp = "^(ACTIVE|ARCHIVED)$",
                message = "Status must be ACTIVE or ARCHIVED"
        )
        String status

) {
}
