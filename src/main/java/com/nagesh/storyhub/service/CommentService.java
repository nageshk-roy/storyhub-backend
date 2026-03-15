package com.nagesh.storyhub.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.nagesh.storyhub.dto.CommentRequest;
import com.nagesh.storyhub.dto.CommentResponse;
import com.nagesh.storyhub.model.Comment;
import com.nagesh.storyhub.model.Post;
import com.nagesh.storyhub.model.UserModel;
import com.nagesh.storyhub.repository.CommentRepository;
import com.nagesh.storyhub.repository.PostRepository;
import com.nagesh.storyhub.repository.UserRepository;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    public CommentResponse addComment(CommentRequest request) {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = postRepository.findById(request.getPostId())
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Comment parent = null;

        if (request.getParentId() != null) {
            parent = commentRepository.findById(request.getParentId())
                    .orElseThrow(() -> new RuntimeException("Parent comment not found"));
        }

        Comment comment = new Comment();

        comment.setContent(request.getContent());
        comment.setPost(post);
        comment.setUser(user);
        comment.setParent(parent);

        Comment saved = commentRepository.save(comment);

        return mapToDTO(saved);
    }

    public List<CommentResponse> getPostComments(Long postId) {

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        List<Comment> comments = commentRepository
                .findByPostAndParentIsNullAndDeletedFalse(post);

        return comments.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public void deleteComment(Long commentId) {

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        comment.setDeleted(true);

        commentRepository.save(comment);
    }

    private CommentResponse mapToDTO(Comment comment) {

        CommentResponse dto = new CommentResponse();

        dto.setId(comment.getId());
        dto.setContent(comment.getContent());
        dto.setAuthorName(comment.getUser().getName());
        dto.setPostId(comment.getPost().getId());

        return dto;
    }
}