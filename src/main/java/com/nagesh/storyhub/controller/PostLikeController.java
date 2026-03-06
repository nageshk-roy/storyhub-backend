package com.nagesh.storyhub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nagesh.storyhub.model.ApiResponse;
import com.nagesh.storyhub.service.PostLikeService;


@RestController
@RequestMapping("/api/posts")
public class PostLikeController {

	@Autowired
	private PostLikeService likeService;

	@PostMapping("/{postId}/like")
	public ResponseEntity<ApiResponse<?>> toggleLike(@PathVariable("postId") Long postId) {

		likeService.toggleLike(postId);

		return ResponseEntity.ok(ApiResponse.success("Like updated"));
	}

	@GetMapping("/{postId}/likes")
	public ResponseEntity<ApiResponse<Long>> getLikes(@PathVariable("postId") Long postId) {

		long count = likeService.getLikeCount(postId);

		return ResponseEntity.ok(ApiResponse.success(count));
	}
}
