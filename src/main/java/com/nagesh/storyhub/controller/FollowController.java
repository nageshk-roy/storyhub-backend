package com.nagesh.storyhub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.nagesh.storyhub.service.FollowService;

@RestController
@RequestMapping("/api/follow")
public class FollowController {

    @Autowired
    private FollowService followService;

    @PostMapping("/{creatorId}")
    public ResponseEntity<?> toggleFollow(@PathVariable Long creatorId) {

        return ResponseEntity.ok(
                followService.toggleFollow(creatorId)
        );
    }
}