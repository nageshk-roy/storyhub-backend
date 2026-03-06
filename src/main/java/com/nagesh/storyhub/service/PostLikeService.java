package com.nagesh.storyhub.service;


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
    private  PostLikeRepository likeRepository;
	@Autowired
    private  PostRepository postRepository;
    @Autowired
    private  UserRepository userRepository;

    @Transactional
    public boolean toggleLike(Long postId) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Optional<PostLike> existingLike = likeRepository.findByUserAndPost(user, post);

        if (existingLike.isPresent()) {
            likeRepository.delete(existingLike.get());
            return false; // Unlike
        }

        PostLike like = new PostLike();
        like.setUser(user);
        like.setPost(post);

        likeRepository.save(like);

        return true; // Liked
    }

    public long getLikeCount(Long postId) {

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        return likeRepository.countByPost(post);
    }
}