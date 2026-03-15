package com.nagesh.storyhub.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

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

    public Map<String,Object> toggleFollow(Long creatorId) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        UserModel follower = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserModel creator = userRepository.findById(creatorId)
                .orElseThrow(() -> new RuntimeException("Creator not found"));

        Optional<Follow> existing = followRepository
                .findByFollowerAndCreator(follower, creator);

        boolean following;

        if(existing.isPresent()){

            followRepository.delete(existing.get());
            following = false;

        }else{

            Follow follow = new Follow();
            follow.setFollower(follower);
            follow.setCreator(creator);

            followRepository.save(follow);
            following = true;
        }

        long followers = followRepository.countByCreator(creator);

        Map<String,Object> response = new HashMap<>();

        response.put("following", following);
        response.put("followers", followers);

        return response;
    }
}