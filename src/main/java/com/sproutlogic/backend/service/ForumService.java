package com.sproutlogic.backend.service;

import com.sproutlogic.backend.dto.ForumCommentDto;
import com.sproutlogic.backend.dto.ForumPostDto;

import java.util.List;
import com.sproutlogic.backend.dto.PageResponseDto;

public interface ForumService {
    ForumPostDto createPost(ForumPostDto dto);
    ForumPostDto getPostById(Long id);
    PageResponseDto<ForumPostDto> getAllPosts(int pageNo, int pageSize, String sortBy, String sortDir);

    ForumCommentDto addComment(ForumCommentDto dto);
    List<ForumCommentDto> getCommentsByPostId(Long postId);

    ForumPostDto updatePost(Long id, ForumPostDto dto);
    void deletePost(Long id);
}
