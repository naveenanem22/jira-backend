package com.jira.app.controller;

import com.jira.app.dto.BoardDTO;
import com.jira.app.service.BoardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/boards")
@RequiredArgsConstructor
@Tag(name = "Boards", description = "Board management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class BoardController {
    
    private final BoardService boardService;
    
    @PostMapping
    @Operation(summary = "Create a new board")
    public ResponseEntity<BoardDTO> createBoard(@Valid @RequestBody BoardDTO boardDTO) {
        BoardDTO response = boardService.createBoard(boardDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping("/{boardId}")
    @Operation(summary = "Get board by ID")
    public ResponseEntity<BoardDTO> getBoard(@PathVariable Long boardId) {
        BoardDTO board = boardService.getBoard(boardId);
        return ResponseEntity.ok(board);
    }
    
    @GetMapping("/{boardId}/with-issues")
    @Operation(summary = "Get board with issues grouped by status")
    public ResponseEntity<Map<String, Object>> getBoardWithIssues(@PathVariable Long boardId) {
        Map<String, Object> response = boardService.getBoardWithIssues(boardId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/project/{projectId}")
    @Operation(summary = "Get all boards in a project")
    public ResponseEntity<List<BoardDTO>> getProjectBoards(@PathVariable Long projectId) {
        List<BoardDTO> boards = boardService.getProjectBoards(projectId);
        return ResponseEntity.ok(boards);
    }
    
    @PutMapping("/{boardId}")
    @Operation(summary = "Update a board")
    public ResponseEntity<BoardDTO> updateBoard(@PathVariable Long boardId,
                                                @Valid @RequestBody BoardDTO boardDTO) {
        BoardDTO response = boardService.updateBoard(boardId, boardDTO);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{boardId}")
    @Operation(summary = "Delete a board")
    public ResponseEntity<Void> deleteBoard(@PathVariable Long boardId) {
        boardService.deleteBoard(boardId);
        return ResponseEntity.noContent().build();
    }
}
