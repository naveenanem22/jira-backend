package com.jira.app.controller;

import com.jira.app.dto.ProjectDTO;
import com.jira.app.security.CustomUserDetails;
import com.jira.app.service.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
@Tag(name = "Projects", description = "Project management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class ProjectController {
    
    private final ProjectService projectService;
    
    @PostMapping
    @Operation(summary = "Create a new project")
    public ResponseEntity<ProjectDTO> createProject(@Valid @RequestBody ProjectDTO projectDTO,
                                                    Authentication authentication) {
        Long leadId = ((CustomUserDetails) authentication.getPrincipal()).getUser().getId();
        ProjectDTO response = projectService.createProject(projectDTO, leadId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping
    @Operation(summary = "Get all projects")
    public ResponseEntity<List<ProjectDTO>> getAllProjects() {
        List<ProjectDTO> projects = projectService.getAllProjects();
        return ResponseEntity.ok(projects);
    }
    
    @GetMapping("/my-projects")
    @Operation(summary = "Get user's projects")
    public ResponseEntity<List<ProjectDTO>> getUserProjects(Authentication authentication) {
        Long leadId = ((CustomUserDetails) authentication.getPrincipal()).getUser().getId();
        List<ProjectDTO> projects = projectService.getUserProjects(leadId);
        return ResponseEntity.ok(projects);
    }
    
    @GetMapping("/{projectId}")
    @Operation(summary = "Get project by ID")
    public ResponseEntity<ProjectDTO> getProject(@PathVariable Long projectId) {
        ProjectDTO project = projectService.getProject(projectId);
        return ResponseEntity.ok(project);
    }
    
    @PutMapping("/{projectId}")
    @Operation(summary = "Update a project")
    public ResponseEntity<ProjectDTO> updateProject(@PathVariable Long projectId,
                                                    @Valid @RequestBody ProjectDTO projectDTO,
                                                    Authentication authentication) {
        Long leadId = ((CustomUserDetails) authentication.getPrincipal()).getUser().getId();
        ProjectDTO response = projectService.updateProject(projectId, projectDTO, leadId);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{projectId}")
    @Operation(summary = "Delete a project")
    public ResponseEntity<Void> deleteProject(@PathVariable Long projectId,
                                             Authentication authentication) {
        Long leadId = ((CustomUserDetails) authentication.getPrincipal()).getUser().getId();
        projectService.deleteProject(projectId, leadId);
        return ResponseEntity.noContent().build();
    }
}
