package com.nagesh.storyhub.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.nagesh.storyhub.model.Follow;
import com.nagesh.storyhub.model.UserModel;
import com.nagesh.storyhub.repository.FollowRepository;
import com.nagesh.storyhub.repository.UserRepository;

@Service

public class FollowService {

	@Autowired
	private FollowRepository followRepository;
	@Autowired
	private UserRepository userRepository;

	public void toggleFollow(Long userId) {

		String email = SecurityContextHolder.getContext().getAuthentication().getName();

		UserModel follower = userRepository.findByEmail(email)
				.orElseThrow(() -> new RuntimeException("User not found"));

		UserModel following = userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("Author not found"));

		if (follower.getId().equals(following.getId())) {
			throw new RuntimeException("You cannot follow yourself");
		}

		var existing = followRepository.findByFollowerAndFollowing(follower, following);

		if (existing.isPresent()) {
			followRepository.delete(existing.get()); // unfollow
		} else {
			Follow follow = new Follow();
			follow.setFollower(follower);
			follow.setFollowing(following);

			followRepository.save(follow);
		}
	}

	public long getFollowers(Long userId) {

		UserModel user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		return followRepository.countByFollowing(user);
	}

	public long getFollowing(Long userId) {

		UserModel user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		return followRepository.countByFollower(user);
	}
}
