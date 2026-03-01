package com.jira.app.dto;

import com.jira.app.entity.SprintStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SprintDTO {
    private Long id;
    
    @NotBlank(message = "Sprint name is required")
    private String name;
    
    private String description;
    
    private LocalDate startDate;
    
    private LocalDate endDate;
    
    @NotNull(message = "Status is required")
    private SprintStatus status;
    
    @NotNull(message = "Project ID is required")
    private Long projectId;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
}
