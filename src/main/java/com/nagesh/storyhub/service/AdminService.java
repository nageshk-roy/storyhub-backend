package com.nagesh.storyhub.service;

import org.springframework.stereotype.Service;

import com.nagesh.storyhub.model.Post;
import com.nagesh.storyhub.model.UserModel;
import com.nagesh.storyhub.repository.PostRepository;
import com.nagesh.storyhub.repository.UserRepository;

@Service
public class AdminService {

	private final UserRepository userRepository;
	private final PostRepository postRepository;

	public AdminService(UserRepository userRepository, PostRepository postRepository) {
		this.userRepository = userRepository;
		this.postRepository = postRepository;
	}

	public void blockUser(Long userId) {

		UserModel user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		user.setBlocked(true);

		userRepository.save(user);
	}

	public void unblockUser(Long userId) {

		UserModel user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		user.setBlocked(false);

		userRepository.save(user);
	}

	public void deletePost(Long postId) {

		Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));

		post.setDeleted(true);

		postRepository.save(post);
	}
}
