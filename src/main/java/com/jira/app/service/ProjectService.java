package com.jira.app.service;

import com.jira.app.dto.ProjectDTO;
import com.jira.app.dto.UserDTO;
import com.jira.app.entity.Project;
import com.jira.app.entity.User;
import com.jira.app.repository.ProjectRepository;
import com.jira.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProjectService {
    
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    
    @Transactional
    public ProjectDTO createProject(ProjectDTO projectDTO, Long leadId) {
        User lead = userRepository.findById(leadId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Project project = Project.builder()
                .name(projectDTO.getName())
                .description(projectDTO.getDescription())
                .lead(lead)
                .build();
        
        Project savedProject = projectRepository.save(project);
        log.info("Project created: {}", savedProject.getName());
        
        return mapToProjectDTO(savedProject);
    }
    
    @Transactional
    public ProjectDTO updateProject(Long projectId, ProjectDTO projectDTO, Long leadId) {
        Project project = projectRepository.findByIdAndLeadId(projectId, leadId)
                .orElseThrow(() -> new RuntimeException("Project not found or you don't have permission"));
        
        project.setName(projectDTO.getName());
        project.setDescription(projectDTO.getDescription());
        
        Project updatedProject = projectRepository.save(project);
        log.info("Project updated: {}", updatedProject.getName());
        
        return mapToProjectDTO(updatedProject);
    }
    
    public ProjectDTO getProject(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        
        return mapToProjectDTO(project);
    }
    
    public List<ProjectDTO> getUserProjects(Long leadId) {
        return projectRepository.findByLeadId(leadId)
                .stream()
                .map(this::mapToProjectDTO)
                .collect(Collectors.toList());
    }
    
    public List<ProjectDTO> getAllProjects() {
        return projectRepository.findAll()
                .stream()
                .map(this::mapToProjectDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public void deleteProject(Long projectId, Long leadId) {
        Project project = projectRepository.findByIdAndLeadId(projectId, leadId)
                .orElseThrow(() -> new RuntimeException("Project not found or you don't have permission"));
        
        projectRepository.delete(project);
        log.info("Project deleted: {}", projectId);
    }
    
    private ProjectDTO mapToProjectDTO(Project project) {
        return ProjectDTO.builder()
                .id(project.getId())
                .name(project.getName())
                .description(project.getDescription())
                .lead(mapToUserDTO(project.getLead()))
                .createdAt(project.getCreatedAt())
                .updatedAt(project.getUpdatedAt())
                .build();
    }
    
    private UserDTO mapToUserDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}
