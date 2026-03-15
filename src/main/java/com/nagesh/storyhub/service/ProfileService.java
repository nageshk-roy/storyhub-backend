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

    public ProfileService(UserRepository userRepository,
                          PostRepository postRepository,
                          FollowRepository followRepository,
                          PostLikeRepository likeRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
        this.followRepository = followRepository;
        this.likeRepository = likeRepository;
    }

    public AuthorProfileResponse getAuthorProfile(Long userId) {

        UserModel user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Get user posts
        List<Post> posts = postRepository.findByAuthorAndDeletedFalse(user);

        // Followers count
        long followers = followRepository.countByCreator(user);

        // Following count
        long following = followRepository.countByFollower(user);

        long totalLikes = 0;

        List<PostSummary> summaries = new ArrayList<>();

        for (Post post : posts) {

            long postLikes = likeRepository.countByPost(post);

            totalLikes += postLikes;

            summaries.add(
                    new PostSummary(
                            post.getId(),
                            post.getTitle(),
                            post.getCoverImage(),
                            user.getId(),
                            user.getName(),
                            post.getViews()
                    )
            );
        }
        AuthorProfileResponse response = new AuthorProfileResponse();

        response.setUserId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setBio(null);
        response.setFollowers(followers);
        response.setFollowing(following);
        response.setTotalLikes(totalLikes);
        response.setPosts(summaries);

        return response;
    }
}