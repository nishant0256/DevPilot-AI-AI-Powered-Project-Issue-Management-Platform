
package com.devpilot.backend.repository;

import com.devpilot.backend.project.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    Page<Project> findByNameContainingIgnoreCase(
            String name,
            Pageable pageable
    );

    Page<Project> findByStatusIgnoreCase(
            String status,
            Pageable pageable
    );

    Page<Project> findByNameContainingIgnoreCaseAndStatusIgnoreCase(
            String name,
            String status,
            Pageable pageable
    );

    // Check duplicate project name
    boolean existsByNameIgnoreCase(String name);

    // Check duplicate name excluding current project
    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);
}
