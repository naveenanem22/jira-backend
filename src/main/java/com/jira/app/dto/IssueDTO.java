package com.jira.app.dto;

import com.jira.app.entity.IssuePriority;
import com.jira.app.entity.IssueStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IssueDTO {
    private Long id;
    
    @NotBlank(message = "Issue title is required")
    private String title;
    
    private String description;
    
    @NotNull(message = "Status is required")
    private IssueStatus status;
    
    @NotNull(message = "Priority is required")
    private IssuePriority priority;
    
    @NotNull(message = "Project ID is required")
    private Long projectId;
    
    private Long assigneeId;
    
    private UserDTO assignee;
    
    @NotNull(message = "Reporter ID is required")
    private Long reporterId;
    
    private UserDTO reporter;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
}
