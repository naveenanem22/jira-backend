package com.jira.app.controller;

import com.jira.app.dto.SprintDTO;
import com.jira.app.entity.SprintStatus;
import com.jira.app.service.SprintService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sprints")
@RequiredArgsConstructor
@Tag(name = "Sprints", description = "Sprint management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class SprintController {
    
    private final SprintService sprintService;
    
    @PostMapping
    @Operation(summary = "Create a new sprint")
    public ResponseEntity<SprintDTO> createSprint(@Valid @RequestBody SprintDTO sprintDTO) {
        SprintDTO response = sprintService.createSprint(sprintDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping("/{sprintId}")
    @Operation(summary = "Get sprint by ID")
    public ResponseEntity<SprintDTO> getSprint(@PathVariable Long sprintId) {
        SprintDTO sprint = sprintService.getSprint(sprintId);
        return ResponseEntity.ok(sprint);
    }
    
    @GetMapping("/project/{projectId}")
    @Operation(summary = "Get all sprints in a project")
    public ResponseEntity<List<SprintDTO>> getProjectSprints(@PathVariable Long projectId) {
        List<SprintDTO> sprints = sprintService.getProjectSprints(projectId);
        return ResponseEntity.ok(sprints);
    }
    
    @GetMapping("/project/{projectId}/active")
    @Operation(summary = "Get active sprints in a project")
    public ResponseEntity<List<SprintDTO>> getActiveProjectSprints(@PathVariable Long projectId) {
        List<SprintDTO> sprints = sprintService.getProjectActiveSprints(projectId);
        return ResponseEntity.ok(sprints);
    }
    
    @PutMapping("/{sprintId}")
    @Operation(summary = "Update a sprint")
    public ResponseEntity<SprintDTO> updateSprint(@PathVariable Long sprintId,
                                                  @Valid @RequestBody SprintDTO sprintDTO) {
        SprintDTO response = sprintService.updateSprint(sprintId, sprintDTO);
        return ResponseEntity.ok(response);
    }
    
    @PatchMapping("/{sprintId}/status/{status}")
    @Operation(summary = "Change sprint status")
    public ResponseEntity<SprintDTO> changeStatus(@PathVariable Long sprintId,
                                                  @PathVariable SprintStatus status) {
        SprintDTO response = sprintService.changeSprintStatus(sprintId, status);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{sprintId}")
    @Operation(summary = "Delete a sprint")
    public ResponseEntity<Void> deleteSprint(@PathVariable Long sprintId) {
        sprintService.deleteSprint(sprintId);
        return ResponseEntity.noContent().build();
    }
}
