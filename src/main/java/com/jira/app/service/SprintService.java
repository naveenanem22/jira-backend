package com.jira.app.service;

import com.jira.app.dto.SprintDTO;
import com.jira.app.entity.Project;
import com.jira.app.entity.Sprint;
import com.jira.app.entity.SprintStatus;
import com.jira.app.repository.ProjectRepository;
import com.jira.app.repository.SprintRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SprintService {
    
    private final SprintRepository sprintRepository;
    private final ProjectRepository projectRepository;
    
    @Transactional
    public SprintDTO createSprint(SprintDTO sprintDTO) {
        Project project = projectRepository.findById(sprintDTO.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));
        
        Sprint sprint = Sprint.builder()
                .name(sprintDTO.getName())
                .description(sprintDTO.getDescription())
                .startDate(sprintDTO.getStartDate())
                .endDate(sprintDTO.getEndDate())
                .status(sprintDTO.getStatus())
                .project(project)
                .build();
        
        Sprint savedSprint = sprintRepository.save(sprint);
        log.info("Sprint created: {}", savedSprint.getName());
        
        return mapToSprintDTO(savedSprint);
    }
    
    @Transactional
    public SprintDTO updateSprint(Long sprintId, SprintDTO sprintDTO) {
        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint not found"));
        
        sprint.setName(sprintDTO.getName());
        sprint.setDescription(sprintDTO.getDescription());
        sprint.setStartDate(sprintDTO.getStartDate());
        sprint.setEndDate(sprintDTO.getEndDate());
        sprint.setStatus(sprintDTO.getStatus());
        
        Sprint updatedSprint = sprintRepository.save(sprint);
        log.info("Sprint updated: {}", updatedSprint.getName());
        
        return mapToSprintDTO(updatedSprint);
    }
    
    @Transactional
    public SprintDTO changeSprintStatus(Long sprintId, SprintStatus status) {
        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint not found"));
        
        sprint.setStatus(status);
        Sprint updatedSprint = sprintRepository.save(sprint);
        log.info("Sprint status changed to: {}", status);
        
        return mapToSprintDTO(updatedSprint);
    }
    
    public SprintDTO getSprint(Long sprintId) {
        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint not found"));
        
        return mapToSprintDTO(sprint);
    }
    
    public List<SprintDTO> getProjectSprints(Long projectId) {
        return sprintRepository.findByProjectId(projectId)
                .stream()
                .map(this::mapToSprintDTO)
                .collect(Collectors.toList());
    }
    
    public List<SprintDTO> getProjectActiveSprints(Long projectId) {
        return sprintRepository.findByProjectIdAndStatus(projectId, SprintStatus.ACTIVE)
                .stream()
                .map(this::mapToSprintDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public void deleteSprint(Long sprintId) {
        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint not found"));
        
        sprintRepository.delete(sprint);
        log.info("Sprint deleted: {}", sprintId);
    }
    
    private SprintDTO mapToSprintDTO(Sprint sprint) {
        return SprintDTO.builder()
                .id(sprint.getId())
                .name(sprint.getName())
                .description(sprint.getDescription())
                .startDate(sprint.getStartDate())
                .endDate(sprint.getEndDate())
                .status(sprint.getStatus())
                .projectId(sprint.getProject().getId())
                .createdAt(sprint.getCreatedAt())
                .updatedAt(sprint.getUpdatedAt())
                .build();
    }
}
