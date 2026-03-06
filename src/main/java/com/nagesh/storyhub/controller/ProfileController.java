package com.nagesh.storyhub.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nagesh.storyhub.dto.AuthorProfileResponse;
import com.nagesh.storyhub.model.ApiResponse;
import com.nagesh.storyhub.service.ProfileService;

@RestController
@RequestMapping("/api/users")
public class ProfileController {

	private final ProfileService profileService;

	public ProfileController(ProfileService profileService) {
		this.profileService = profileService;
	}

	@GetMapping("/{userId}/profile")
	public ResponseEntity<ApiResponse<AuthorProfileResponse>> getProfile(@PathVariable("userId") Long userId) {

		AuthorProfileResponse profile = profileService.getAuthorProfile(userId);

		return ResponseEntity.ok(ApiResponse.success(profile));
	}
}
