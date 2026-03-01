package com.jira.app.service;

import com.jira.app.dto.BoardDTO;
import com.jira.app.entity.Board;
import com.jira.app.entity.Issue;
import com.jira.app.entity.IssueStatus;
import com.jira.app.entity.Project;
import com.jira.app.repository.BoardRepository;
import com.jira.app.repository.IssueRepository;
import com.jira.app.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class BoardService {
    
    private final BoardRepository boardRepository;
    private final ProjectRepository projectRepository;
    private final IssueRepository issueRepository;
    
    @Transactional
    public BoardDTO createBoard(BoardDTO boardDTO) {
        Project project = projectRepository.findById(boardDTO.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));
        
        Board board = Board.builder()
                .name(boardDTO.getName())
                .type(boardDTO.getType())
                .project(project)
                .build();
        
        Board savedBoard = boardRepository.save(board);
        log.info("Board created: {}", savedBoard.getName());
        
        return mapToBoardDTO(savedBoard);
    }
    
    @Transactional
    public BoardDTO updateBoard(Long boardId, BoardDTO boardDTO) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new RuntimeException("Board not found"));
        
        board.setName(boardDTO.getName());
        board.setType(boardDTO.getType());
        
        Board updatedBoard = boardRepository.save(board);
        log.info("Board updated: {}", updatedBoard.getName());
        
        return mapToBoardDTO(updatedBoard);
    }
    
    public BoardDTO getBoard(Long boardId) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new RuntimeException("Board not found"));
        
        return mapToBoardDTO(board);
    }
    
    public List<BoardDTO> getProjectBoards(Long projectId) {
        return boardRepository.findByProjectId(projectId)
                .stream()
                .map(this::mapToBoardDTO)
                .collect(Collectors.toList());
    }
    
    public Map<String, Object> getBoardWithIssues(Long boardId) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new RuntimeException("Board not found"));
        
        List<Issue> issues = issueRepository.findByProjectId(board.getProject().getId());
        
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("board", mapToBoardDTO(board));
        
        // Group issues by status
        Map<IssueStatus, List<Issue>> issuesByStatus = issues.stream()
                .collect(Collectors.groupingBy(Issue::getStatus));
        
        response.put("columns", issuesByStatus);
        
        return response;
    }
    
    @Transactional
    public void deleteBoard(Long boardId) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new RuntimeException("Board not found"));
        
        boardRepository.delete(board);
        log.info("Board deleted: {}", boardId);
    }
    
    private BoardDTO mapToBoardDTO(Board board) {
        return BoardDTO.builder()
                .id(board.getId())
                .name(board.getName())
                .type(board.getType())
                .projectId(board.getProject().getId())
                .createdAt(board.getCreatedAt())
                .updatedAt(board.getUpdatedAt())
                .build();
    }
}
