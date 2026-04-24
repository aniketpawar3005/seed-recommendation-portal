package com.sproutlogic.backend.controller;

import com.sproutlogic.backend.dto.ForumCommentDto;
import com.sproutlogic.backend.dto.ForumPostDto;
import com.sproutlogic.backend.dto.PageResponseDto;
import com.sproutlogic.backend.service.ForumService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/forum")
@AllArgsConstructor
public class ForumController {

    private ForumService forumService;

    @PostMapping("/posts")
    public ResponseEntity<ForumPostDto> createPost(@Valid @RequestBody ForumPostDto dto) {
        return new ResponseEntity<>(forumService.createPost(dto), HttpStatus.CREATED);
    }

    @GetMapping("/posts/{id}")
    public ResponseEntity<ForumPostDto> getPost(@PathVariable("id") Long id) {
        return ResponseEntity.ok(forumService.getPostById(id));
    }

    @GetMapping("/posts")
    public ResponseEntity<PageResponseDto<ForumPostDto>> getAllPosts(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(forumService.getAllPosts(pageNo, pageSize, sortBy, sortDir));
    }

    @PostMapping("/comments")
    public ResponseEntity<ForumCommentDto> addComment(@Valid @RequestBody ForumCommentDto dto) {
        return new ResponseEntity<>(forumService.addComment(dto), HttpStatus.CREATED);
    }

    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<ForumCommentDto>> getCommentsByPost(@PathVariable("postId") Long postId) {
        return ResponseEntity.ok(forumService.getCommentsByPostId(postId));
    }

    @PutMapping("/posts/{id}")
    public ResponseEntity<ForumPostDto> updatePost(@PathVariable("id") Long id, @Valid @RequestBody ForumPostDto dto) {
        return ResponseEntity.ok(forumService.updatePost(id, dto));
    }

    @DeleteMapping("/posts/{id}")
    public ResponseEntity<String> deletePost(@PathVariable("id") Long id) {
        forumService.deletePost(id);
        return ResponseEntity.ok("Post deleted successfully");
    }
}
