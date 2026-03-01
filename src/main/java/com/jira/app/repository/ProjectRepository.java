package com.jira.app.repository;

import com.jira.app.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByLeadId(Long leadId);
    Optional<Project> findByIdAndLeadId(Long id, Long leadId);
}
