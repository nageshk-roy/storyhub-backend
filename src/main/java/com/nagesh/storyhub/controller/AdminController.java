package com.nagesh.storyhub.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nagesh.storyhub.model.ApiResponse;
import com.nagesh.storyhub.service.AdminService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

	private final AdminService adminService;

	public AdminController(AdminService adminService) {
		this.adminService = adminService;
	}

	@PutMapping("/block-user/{userId}")
	public ResponseEntity<ApiResponse<String>> blockUser(@PathVariable("userId") Long userId) {

		adminService.blockUser(userId);

		return ResponseEntity.ok(ApiResponse.success("User blocked"));
	}

	@PutMapping("/unblock-user/{userId}")
	public ResponseEntity<ApiResponse<String>> unblockUser(@PathVariable("userId") Long userId) {

		adminService.unblockUser(userId);

		return ResponseEntity.ok(ApiResponse.success("User unblocked"));
	}

	@DeleteMapping("/delete-post/{postId}")
	public ResponseEntity<ApiResponse<String>> deletePost(@PathVariable("postId") Long postId) {

		adminService.deletePost(postId);

		return ResponseEntity.ok(ApiResponse.success("Post removed"));
	}
}
