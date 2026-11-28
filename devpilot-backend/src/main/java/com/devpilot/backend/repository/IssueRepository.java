
package com.devpilot.backend.repository;

import com.devpilot.backend.issue.Issue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    List<Issue> findByProject_Id(Long projectId);

    List<Issue> findByStatusIgnoreCase(String status);

    List<Issue> findByProject_IdAndStatusIgnoreCase(
            Long projectId,
            String status
    );

    // Check whether a project has any issues
    boolean existsByProject_Id(Long projectId);

    // Check duplicate issue title inside the same project
    boolean existsByProject_IdAndTitleIgnoreCase(
            Long projectId,
            String title
    );

    // Check duplicate title while excluding current issue
    boolean existsByProject_IdAndTitleIgnoreCaseAndIdNot(
            Long projectId,
            String title,
            Long issueId
    );

    // Search and filter issues with pagination
    @Query("""
            SELECT i FROM Issue i
            WHERE (:title IS NULL OR
                   LOWER(i.title) LIKE LOWER(CONCAT('%', :title, '%')))
            AND (:status IS NULL OR
                 LOWER(i.status) = LOWER(:status))
            AND (:priority IS NULL OR
                 LOWER(i.priority) = LOWER(:priority))
            AND (:projectId IS NULL OR
                 i.project.id = :projectId)
            """)
    Page<Issue> searchIssues(
            @Param("title") String title,
            @Param("status") String status,
            @Param("priority") String priority,
            @Param("projectId") Long projectId,
            Pageable pageable
    );
}
