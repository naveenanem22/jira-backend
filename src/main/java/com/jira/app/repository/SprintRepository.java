package com.jira.app.repository;

import com.jira.app.entity.Sprint;
import com.jira.app.entity.SprintStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SprintRepository extends JpaRepository<Sprint, Long> {
    List<Sprint> findByProjectId(Long projectId);
    List<Sprint> findByProjectIdAndStatus(Long projectId, SprintStatus status);
    Optional<Sprint> findByIdAndProjectId(Long id, Long projectId);
}
