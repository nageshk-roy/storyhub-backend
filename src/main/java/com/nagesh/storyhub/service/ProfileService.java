package com.nagesh.storyhub.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.nagesh.storyhub.dto.AuthorProfileResponse;
import com.nagesh.storyhub.dto.PostSummary;
import com.nagesh.storyhub.model.Post;
import com.nagesh.storyhub.model.UserModel;
import com.nagesh.storyhub.repository.FollowRepository;
import com.nagesh.storyhub.repository.PostLikeRepository;
import com.nagesh.storyhub.repository.PostRepository;
import com.nagesh.storyhub.repository.UserRepository;

@Service
public class ProfileService {

	private final UserRepository userRepository;
	private final PostRepository postRepository;
	private final FollowRepository followRepository;
	private final PostLikeRepository likeRepository;

	public ProfileService(UserRepository userRepository, PostRepository postRepository,
			FollowRepository followRepository, PostLikeRepository likeRepository) {
		this.userRepository = userRepository;
		this.postRepository = postRepository;
		this.followRepository = followRepository;
		this.likeRepository = likeRepository;
	}

	public AuthorProfileResponse getAuthorProfile(Long userId) {

		UserModel user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		List<Post> posts = postRepository.findByAuthor(user);

		long followers = followRepository.countByFollowing(user);
		long following = followRepository.countByFollower(user);

		long totalLikes = 0;

		List<PostSummary> summaries = new ArrayList<>();

		for (Post post : posts) {

			totalLikes += likeRepository.countByPost(post);

			summaries.add(new PostSummary(post.getId(), post.getTitle(), post.getViews()));
		}

		AuthorProfileResponse response = new AuthorProfileResponse();

		response.setUserId(user.getId());
		response.setName(user.getName());
		response.setEmail(user.getEmail());
		response.setFollowers(followers);
		response.setFollowing(following);
		response.setTotalLikes(totalLikes);
		response.setPosts(summaries);

		return response;
	}
}
