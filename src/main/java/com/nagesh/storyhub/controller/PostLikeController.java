package com.nagesh.storyhub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.nagesh.storyhub.model.ApiResponse;
import com.nagesh.storyhub.service.PostLikeService;

@RestController
@RequestMapping("/api/posts")
public class PostLikeController {

    @Autowired
    private PostLikeService postLikeService;

    // Like / Unlike toggle
    @PostMapping("/{postId}/like")
    public ResponseEntity<?> toggleLike(@PathVariable("postId") Long postId) {

        return ResponseEntity.ok(postLikeService.toggleLike(postId));
    }

    // Get total likes
    @GetMapping("/{postId}/likes")
    public ResponseEntity<ApiResponse<Long>> getLikes(@PathVariable("postId") Long postId) {

        long count = postLikeService.getLikeCount(postId);

        return ResponseEntity.ok(ApiResponse.success(count));
    }
}