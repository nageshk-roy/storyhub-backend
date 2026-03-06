package com.nagesh.storyhub.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.nagesh.storyhub.model.UserModel;
import com.nagesh.storyhub.repository.UserRepository;

@Service

public class CustomUserDetailsService implements UserDetailsService {
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String email) {
		System.out.println("email::::::" + email);
		UserModel user = userRepository.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("User not found"));
		 // ✅ Blocked user check
        if (user.isBlocked()) {
            throw new RuntimeException("Your account has been blocked by admin");
        }
		return org.springframework.security.core.userdetails.User.builder().username(user.getEmail())
				.password(user.getPassword()).roles(user.getRole().name()) // ✅ IMPORTANT
				.build();
	}
}