package com.jira.app.dto;

import com.jira.app.entity.BoardType;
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
public class BoardDTO {
    private Long id;
    
    @NotBlank(message = "Board name is required")
    private String name;
    
    @NotNull(message = "Board type is required")
    private BoardType type;
    
    @NotNull(message = "Project ID is required")
    private Long projectId;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
}
