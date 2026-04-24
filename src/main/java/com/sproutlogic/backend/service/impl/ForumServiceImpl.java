package com.sproutlogic.backend.service.impl;

import com.sproutlogic.backend.dto.ForumCommentDto;
import com.sproutlogic.backend.dto.ForumPostDto;
import com.sproutlogic.backend.dto.PageResponseDto;
import com.sproutlogic.backend.entity.ForumComment;
import com.sproutlogic.backend.entity.ForumPost;
import com.sproutlogic.backend.entity.User;
import com.sproutlogic.backend.exception.ResourceNotFoundException;
import com.sproutlogic.backend.repository.ForumCommentRepository;
import com.sproutlogic.backend.repository.ForumPostRepository;
import com.sproutlogic.backend.repository.UserRepository;
import com.sproutlogic.backend.service.ForumService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional
public class ForumServiceImpl implements ForumService {

    private ForumPostRepository postRepository;
    private ForumCommentRepository commentRepository;
    private UserRepository userRepository;

    @Override
    public ForumPostDto createPost(ForumPostDto dto) {
        User author = userRepository.findById(dto.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + dto.getAuthorId()));

        ForumPost post = new ForumPost();
        post.setTitle(dto.getTitle());
        post.setContent(dto.getContent());
        post.setCreatedAt(LocalDateTime.now());
        post.setAuthor(author);

        ForumPost saved = postRepository.save(post);
        return mapToPostDto(saved);
    }

    @Override
    public ForumPostDto getPostById(Long id) {
        ForumPost post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));
        return mapToPostDto(post);
    }

    @Override
    public PageResponseDto<ForumPostDto> getAllPosts(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<ForumPost> items = postRepository.findAll(pageable);
        List<ForumPostDto> content = items.getContent().stream().map(this::mapToPostDto).collect(Collectors.toList());

        return new PageResponseDto<>(content, items.getNumber(), items.getSize(),
                items.getTotalElements(), items.getTotalPages(), items.isLast());
    }

    @Override
    public ForumCommentDto addComment(ForumCommentDto dto) {
        User author = userRepository.findById(dto.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + dto.getAuthorId()));
        
        ForumPost post = postRepository.findById(dto.getPostId())
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + dto.getPostId()));

        ForumComment comment = new ForumComment();
        comment.setContent(dto.getContent());
        comment.setCreatedAt(LocalDateTime.now());
        comment.setPost(post);
        comment.setAuthor(author);

        ForumComment saved = commentRepository.save(comment);
        return mapToCommentDto(saved);
    }

    @Override
    public List<ForumCommentDto> getCommentsByPostId(Long postId) {
        return commentRepository.findByPostId(postId).stream().map(this::mapToCommentDto).collect(Collectors.toList());
    }

    @Override
    public ForumPostDto updatePost(Long id, ForumPostDto dto) {
        ForumPost post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));
        post.setTitle(dto.getTitle());
        post.setContent(dto.getContent());
        ForumPost updated = postRepository.save(post);
        return mapToPostDto(updated);
    }

    @Override
    public void deletePost(Long id) {
        ForumPost post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));
        postRepository.delete(post);
    }

    private ForumPostDto mapToPostDto(ForumPost entity) {
        ForumPostDto dto = new ForumPostDto();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setContent(entity.getContent());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setAuthorId(entity.getAuthor().getId());
        dto.setAuthor(entity.getAuthor().getName());
        dto.setAuthorRole(entity.getAuthor().getRole());
        return dto;
    }

    private ForumCommentDto mapToCommentDto(ForumComment entity) {
        ForumCommentDto dto = new ForumCommentDto();
        dto.setId(entity.getId());
        dto.setContent(entity.getContent());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setPostId(entity.getPost().getId());
        dto.setAuthorId(entity.getAuthor().getId());
        dto.setAuthor(entity.getAuthor().getName());
        dto.setAuthorRole(entity.getAuthor().getRole());
        return dto;
    }
}
