package com.nagesh.storyhub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nagesh.storyhub.dto.CommentRequest;
import com.nagesh.storyhub.model.ApiResponse;
import com.nagesh.storyhub.model.Comment;
import com.nagesh.storyhub.service.CommentService;


@RestController
@RequestMapping("/api/comments")
public class CommentController {

	@Autowired
	private CommentService commentService;

	@PostMapping
	public ResponseEntity<ApiResponse<Comment>> addComment(@RequestBody CommentRequest request) {

		Comment comment = commentService.addComment(request);

		return ResponseEntity.ok(ApiResponse.success(comment));
	}

	@GetMapping("/post/{postId}")
	public ResponseEntity<ApiResponse<List<Comment>>> getComments(@PathVariable("postId") Long postId) {

		List<Comment> comments = commentService.getPostComments(postId);

		return ResponseEntity.ok(ApiResponse.success(comments));
	}

	@DeleteMapping("/{commentId}")
	public ResponseEntity<ApiResponse<?>> deleteComment(@PathVariable("commentId") Long commentId) {

		commentService.deleteComment(commentId);

		return ResponseEntity.ok(ApiResponse.success("Comment deleted"));
	}
}
