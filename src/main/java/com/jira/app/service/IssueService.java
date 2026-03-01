package com.jira.app.service;

import com.jira.app.dto.IssueDTO;
import com.jira.app.dto.UserDTO;
import com.jira.app.entity.Issue;
import com.jira.app.entity.IssueStatus;
import com.jira.app.entity.Project;
import com.jira.app.entity.User;
import com.jira.app.repository.IssueRepository;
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
public class IssueService {
    
    private final IssueRepository issueRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    
    @Transactional
    public IssueDTO createIssue(IssueDTO issueDTO, Long reporterId) {
        Project project = projectRepository.findById(issueDTO.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));
        
        User reporter = userRepository.findById(reporterId)
                .orElseThrow(() -> new RuntimeException("Reporter not found"));
        
        User assignee = null;
        if (issueDTO.getAssigneeId() != null) {
            assignee = userRepository.findById(issueDTO.getAssigneeId())
                    .orElseThrow(() -> new RuntimeException("Assignee not found"));
        }
        
        Issue issue = Issue.builder()
                .title(issueDTO.getTitle())
                .description(issueDTO.getDescription())
                .status(issueDTO.getStatus())
                .priority(issueDTO.getPriority())
                .project(project)
                .reporter(reporter)
                .assignee(assignee)
                .build();
        
        Issue savedIssue = issueRepository.save(issue);
        log.info("Issue created: {}", savedIssue.getTitle());
        
        return mapToIssueDTO(savedIssue);
    }
    
    @Transactional
    public IssueDTO updateIssue(Long issueId, IssueDTO issueDTO) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));
        
        issue.setTitle(issueDTO.getTitle());
        issue.setDescription(issueDTO.getDescription());
        issue.setStatus(issueDTO.getStatus());
        issue.setPriority(issueDTO.getPriority());
        
        if (issueDTO.getAssigneeId() != null) {
            User assignee = userRepository.findById(issueDTO.getAssigneeId())
                    .orElseThrow(() -> new RuntimeException("Assignee not found"));
            issue.setAssignee(assignee);
        } else {
            issue.setAssignee(null);
        }
        
        Issue updatedIssue = issueRepository.save(issue);
        log.info("Issue updated: {}", updatedIssue.getTitle());
        
        return mapToIssueDTO(updatedIssue);
    }
    
    @Transactional
    public IssueDTO assignIssue(Long issueId, Long assigneeId) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));
        
        User assignee = userRepository.findById(assigneeId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        issue.setAssignee(assignee);
        Issue updatedIssue = issueRepository.save(issue);
        log.info("Issue assigned to user: {}", assignee.getUsername());
        
        return mapToIssueDTO(updatedIssue);
    }
    
    @Transactional
    public IssueDTO changeIssueStatus(Long issueId, IssueStatus status) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));
        
        issue.setStatus(status);
        Issue updatedIssue = issueRepository.save(issue);
        log.info("Issue status changed to: {}", status);
        
        return mapToIssueDTO(updatedIssue);
    }
    
    public IssueDTO getIssue(Long issueId) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));
        
        return mapToIssueDTO(issue);
    }
    
    public List<IssueDTO> getProjectIssues(Long projectId) {
        return issueRepository.findByProjectId(projectId)
                .stream()
                .map(this::mapToIssueDTO)
                .collect(Collectors.toList());
    }
    
    public List<IssueDTO> getProjectIssuesByStatus(Long projectId, IssueStatus status) {
        return issueRepository.findByProjectIdAndStatus(projectId, status)
                .stream()
                .map(this::mapToIssueDTO)
                .collect(Collectors.toList());
    }
    
    public List<IssueDTO> getUserAssignedIssues(Long userId) {
        return issueRepository.findByAssigneeId(userId)
                .stream()
                .map(this::mapToIssueDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public void deleteIssue(Long issueId) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));
        
        issueRepository.delete(issue);
        log.info("Issue deleted: {}", issueId);
    }
    
    private IssueDTO mapToIssueDTO(Issue issue) {
        return IssueDTO.builder()
                .id(issue.getId())
                .title(issue.getTitle())
                .description(issue.getDescription())
                .status(issue.getStatus())
                .priority(issue.getPriority())
                .projectId(issue.getProject().getId())
                .assigneeId(issue.getAssignee() != null ? issue.getAssignee().getId() : null)
                .assignee(issue.getAssignee() != null ? mapToUserDTO(issue.getAssignee()) : null)
                .reporterId(issue.getReporter().getId())
                .reporter(mapToUserDTO(issue.getReporter()))
                .createdAt(issue.getCreatedAt())
                .updatedAt(issue.getUpdatedAt())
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
