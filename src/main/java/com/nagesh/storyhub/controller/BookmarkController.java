package com.nagesh.storyhub.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nagesh.storyhub.model.ApiResponse;
import com.nagesh.storyhub.model.Bookmark;
import com.nagesh.storyhub.service.BookmarkService;

@RestController
@RequestMapping("/api/bookmarks")
public class BookmarkController {

    private final BookmarkService bookmarkService;

    public BookmarkController(BookmarkService bookmarkService) {
        this.bookmarkService = bookmarkService;
    }

    @PostMapping("/{postId}")
    public ResponseEntity<ApiResponse<String>> toggleBookmark(
            @PathVariable("postId") Long postId) {

        bookmarkService.toggleBookmark(postId);

        return ResponseEntity.ok(ApiResponse.success("Bookmark updated"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Bookmark>>> getBookmarks() {

        List<Bookmark> bookmarks = bookmarkService.getUserBookmarks();

        return ResponseEntity.ok(ApiResponse.success(bookmarks));
    }
}
