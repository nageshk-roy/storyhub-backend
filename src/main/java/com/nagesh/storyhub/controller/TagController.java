package com.nagesh.storyhub.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nagesh.storyhub.model.ApiResponse;
import com.nagesh.storyhub.model.Tag;
import com.nagesh.storyhub.service.TagService;

@RestController
@RequestMapping("/api/tags")
public class TagController {

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Tag>> createTag(
            @RequestParam String name) {

        Tag tag = tagService.createTag(name);

        return ResponseEntity.ok(ApiResponse.success(tag));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Tag>>> getTags() {

        List<Tag> tags = tagService.getAllTags();

        return ResponseEntity.ok(ApiResponse.success(tags));
    }
}