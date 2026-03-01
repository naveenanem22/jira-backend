package com.jira.app.controller;

import com.jira.app.dto.IssueDTO;
import com.jira.app.entity.IssueStatus;
import com.jira.app.security.CustomUserDetails;
import com.jira.app.service.IssueService;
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
@RequestMapping("/issues")
@RequiredArgsConstructor
@Tag(name = "Issues", description = "Issue management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class IssueController {
    
    private final IssueService issueService;
    
    @PostMapping
    @Operation(summary = "Create a new issue")
    public ResponseEntity<IssueDTO> createIssue(@Valid @RequestBody IssueDTO issueDTO,
                                                Authentication authentication) {
        Long reporterId = ((CustomUserDetails) authentication.getPrincipal()).getUser().getId();
        IssueDTO response = issueService.createIssue(issueDTO, reporterId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping("/{issueId}")
    @Operation(summary = "Get issue by ID")
    public ResponseEntity<IssueDTO> getIssue(@PathVariable Long issueId) {
        IssueDTO issue = issueService.getIssue(issueId);
        return ResponseEntity.ok(issue);
    }
    
    @GetMapping("/project/{projectId}")
    @Operation(summary = "Get all issues in a project")
    public ResponseEntity<List<IssueDTO>> getProjectIssues(@PathVariable Long projectId) {
        List<IssueDTO> issues = issueService.getProjectIssues(projectId);
        return ResponseEntity.ok(issues);
    }
    
    @GetMapping("/project/{projectId}/status/{status}")
    @Operation(summary = "Get issues by project and status")
    public ResponseEntity<List<IssueDTO>> getProjectIssuesByStatus(@PathVariable Long projectId,
                                                                   @PathVariable IssueStatus status) {
        List<IssueDTO> issues = issueService.getProjectIssuesByStatus(projectId, status);
        return ResponseEntity.ok(issues);
    }
    
    @GetMapping("/assigned-to-me")
    @Operation(summary = "Get issues assigned to current user")
    public ResponseEntity<List<IssueDTO>> getMyAssignedIssues(Authentication authentication) {
        Long userId = ((CustomUserDetails) authentication.getPrincipal()).getUser().getId();
        List<IssueDTO> issues = issueService.getUserAssignedIssues(userId);
        return ResponseEntity.ok(issues);
    }
    
    @PutMapping("/{issueId}")
    @Operation(summary = "Update an issue")
    public ResponseEntity<IssueDTO> updateIssue(@PathVariable Long issueId,
                                                @Valid @RequestBody IssueDTO issueDTO) {
        IssueDTO response = issueService.updateIssue(issueId, issueDTO);
        return ResponseEntity.ok(response);
    }
    
    @PatchMapping("/{issueId}/assign/{userId}")
    @Operation(summary = "Assign issue to a user")
    public ResponseEntity<IssueDTO> assignIssue(@PathVariable Long issueId,
                                                @PathVariable Long userId) {
        IssueDTO response = issueService.assignIssue(issueId, userId);
        return ResponseEntity.ok(response);
    }
    
    @PatchMapping("/{issueId}/status/{status}")
    @Operation(summary = "Change issue status")
    public ResponseEntity<IssueDTO> changeStatus(@PathVariable Long issueId,
                                                 @PathVariable IssueStatus status) {
        IssueDTO response = issueService.changeIssueStatus(issueId, status);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{issueId}")
    @Operation(summary = "Delete an issue")
    public ResponseEntity<Void> deleteIssue(@PathVariable Long issueId) {
        issueService.deleteIssue(issueId);
        return ResponseEntity.noContent().build();
    }
}
