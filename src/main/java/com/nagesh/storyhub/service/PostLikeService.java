package com.nagesh.storyhub.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nagesh.storyhub.model.Post;
import com.nagesh.storyhub.model.PostLike;
import com.nagesh.storyhub.model.UserModel;
import com.nagesh.storyhub.repository.PostLikeRepository;
import com.nagesh.storyhub.repository.PostRepository;
import com.nagesh.storyhub.repository.UserRepository;

@Service
public class PostLikeService {

    @Autowired
    private PostLikeRepository likeRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public Map<String, Object> toggleLike(Long postId) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Optional<PostLike> existingLike = likeRepository.findByUserAndPost(user, post);

        boolean liked;

        if (existingLike.isPresent()) {

            likeRepository.delete(existingLike.get());

            liked = false;

        } else {

            PostLike like = new PostLike();
            like.setUser(user);
            like.setPost(post);

            likeRepository.save(like);

            liked = true;
        }

        long totalLikes = likeRepository.countByPost(post);

        Map<String, Object> response = new HashMap<>();
        response.put("liked", liked);
        response.put("likes", totalLikes);

        return response;
    }

    public long getLikeCount(Long postId) {

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        return likeRepository.countByPost(post);
    }
}