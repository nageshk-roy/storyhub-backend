package com.nagesh.storyhub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nagesh.storyhub.model.ApiResponse;
import com.nagesh.storyhub.service.FollowService;


@RestController
@RequestMapping("/api/users")
public class FollowController {

	@Autowired
	private FollowService followService;

	@PostMapping("/{userId}/follow")
	public ResponseEntity<ApiResponse<?>> toggleFollow(@PathVariable("userId") Long userId) {

		followService.toggleFollow(userId);

		return ResponseEntity.ok(ApiResponse.success("Follow status updated"));
	}

	@GetMapping("/{userId}/followers")
	public ResponseEntity<ApiResponse<Long>> getFollowers(@PathVariable("userId") Long userId) {

		long count = followService.getFollowers(userId);

		return ResponseEntity.ok(ApiResponse.success(count));
	}

	@GetMapping("/{userId}/following")
	public ResponseEntity<ApiResponse<Long>> getFollowing(@PathVariable("userId") Long userId) {

		long count = followService.getFollowing(userId);

		return ResponseEntity.ok(ApiResponse.success(count));
	}
}
