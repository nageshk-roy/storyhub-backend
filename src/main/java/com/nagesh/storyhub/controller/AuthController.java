package com.nagesh.storyhub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nagesh.storyhub.config.JwtUtil;
import com.nagesh.storyhub.dto.AuthResponse;
import com.nagesh.storyhub.dto.LoginRequest;
import com.nagesh.storyhub.dto.RegisterRequest;
import com.nagesh.storyhub.model.ApiResponse;
import com.nagesh.storyhub.model.RefreshToken;
import com.nagesh.storyhub.model.UserModel;
import com.nagesh.storyhub.repository.RefreshTokenRepository;
import com.nagesh.storyhub.repository.UserRepository;
import com.nagesh.storyhub.service.AuthService;
import com.nagesh.storyhub.service.RefreshTokenService;

@RestController
@RequestMapping("/api/auth")

public class AuthController {

	@Autowired
	private AuthService authService;
	@Autowired
	private RefreshTokenService refreshTokenService;

	@Autowired
	private RefreshTokenRepository refreshTokenRepository;
	@Autowired
	private JwtUtil jwtUtil;
	@Autowired
	private UserRepository userRepository;

	@PostMapping("/register")
	public ResponseEntity<ApiResponse<AuthResponse>> register(@RequestBody RegisterRequest request) {

	    AuthResponse response = authService.register(request);

	    return ResponseEntity.ok(ApiResponse.success(response));
	}

	@PostMapping("/login")
	public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginRequest request) {

	    AuthResponse response = authService.login(request);

	    return ResponseEntity.ok(ApiResponse.success(response));
	}
	@PostMapping("/refresh")
	public ResponseEntity<ApiResponse<AuthResponse>> refresh(@RequestParam("refreshToken") String refreshToken) {

		RefreshToken token = refreshTokenRepository.findByToken(refreshToken)
				.orElseThrow(() -> new RuntimeException("Invalid refresh token"));

		refreshTokenService.verifyExpiration(token);

		UserModel user = token.getUser();

		String newAccessToken = jwtUtil.generateAccessToken(user);

		return ResponseEntity.ok(ApiResponse.success(new AuthResponse(newAccessToken, refreshToken)));
	}

	@GetMapping("/verify")
	public ResponseEntity<String> verifyEmail(@RequestParam String token) {

		UserModel user = userRepository.findByVerificationToken(token)
				.orElseThrow(() -> new RuntimeException("Invalid token"));

		user.setEnabled(true);
		user.setVerificationToken(null);

		userRepository.save(user);

		return ResponseEntity.ok("Email verified successfully");
	}
}