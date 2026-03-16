package com.nagesh.storyhub.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nagesh.storyhub.config.JwtUtil;
import com.nagesh.storyhub.dto.AuthResponse;
import com.nagesh.storyhub.dto.LoginRequest;
import com.nagesh.storyhub.dto.RegisterRequest;
import com.nagesh.storyhub.model.RefreshToken;
import com.nagesh.storyhub.model.UserModel;
import com.nagesh.storyhub.repository.RefreshTokenRepository;
import com.nagesh.storyhub.repository.UserRepository;

@Service
public class AuthService {

	@Autowired
	private  UserRepository userRepository;
	@Autowired
	private  PasswordEncoder passwordEncoder;
	@Autowired
	private  JwtUtil jwtUtil;
	@Autowired
	private  AuthenticationManager authenticationManager;
	@Autowired
	private RefreshTokenService refreshTokenService;
	
	@Autowired
	private RefreshTokenRepository refreshTokenRepository;
	
	//@Autowired
	//private EmailService emailservice;

	public AuthResponse register(RegisterRequest request) {

		if (userRepository.findByEmail(request.getEmail()).isPresent()) {
			throw new RuntimeException("Email already exists");
		}

		UserModel user = new UserModel();
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setRole(Role.WRITER);
		userRepository.save(user);

		String token = jwtUtil.generateToken(user);
		System.out.println("token::::::::::"+token);
		RefreshToken refreshToken =
	            refreshTokenService.createRefreshToken(user);
		//String token = UUID.randomUUID().toString();
	    user.setVerificationToken(token);

	    userRepository.save(user);

	   // emailservice.sendVerificationEmail(user.getEmail(), token);
		return new AuthResponse(token,refreshToken.getToken());
	}
	@Transactional
	public AuthResponse login(LoginRequest request) {
		System.out.println("email::::::::::"+request.getEmail());
		System.out.println("Password::::::::::"+request.getPassword());
		authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
		System.out.println("password::::::::::"+request.getEmail());
		UserModel user = userRepository.findByEmail(request.getEmail()).get();
		String accessToken = jwtUtil.generateToken(user);

		refreshTokenRepository.deleteByUser(user); // remove old
	    RefreshToken refreshToken =
	            refreshTokenService.createRefreshToken(user);

	    return new AuthResponse(accessToken, refreshToken.getToken());
	}
}