package com.nagesh.storyhub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.nagesh.storyhub.dto.PostRequest;
import com.nagesh.storyhub.model.ApiResponse;
import com.nagesh.storyhub.model.PageResponse;
import com.nagesh.storyhub.model.Post;
import com.nagesh.storyhub.service.FileStorageService;
import com.nagesh.storyhub.service.PostService;

@RestController
@RequestMapping("/api/posts")
public class PostController {

	private final PostService postService;

	public PostController(PostService postService) {
		this.postService = postService;
	}

	@Autowired
	private FileStorageService fileStorageService;

	@PostMapping(value = "/create", consumes = "multipart/form-data")
	//@PreAuthorize("hasRole('USER')")
	public ResponseEntity<ApiResponse<Post>> createPost(
	        @RequestParam String title,
	        @RequestParam String content,
	        @RequestParam(defaultValue = "PUBLISHED") String status,
	        @RequestParam(required = false) MultipartFile image
	) {

	    String imageName = null;

	    if (image != null && !image.isEmpty()) {
	        imageName = fileStorageService.storeFile(image);
	    }

	    PostRequest request = new PostRequest();
	    request.setTitle(title);
	    request.setContent(content);
	    request.setStatus(status);
	    Post post = postService.createPost(request, imageName);

	    return ResponseEntity.ok(ApiResponse.success(post));
	}
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Post>> getPostById(@PathVariable Long id) {

	    Post post = postService.getPostById(id);

	    return ResponseEntity.ok(ApiResponse.success(post));
	}

	@GetMapping
	public ResponseEntity<ApiResponse<PageResponse<Post>>> getAll(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "createdAt") String sortBy) {

		PageResponse<Post> posts = postService.getPublishedPosts(page, size, sortBy);

		return ResponseEntity.ok(ApiResponse.success(posts));
	}

	@GetMapping("/search")
	public ResponseEntity<ApiResponse<PageResponse<Post>>> search(@RequestParam String keyword,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "createdAt") String sortBy) {

		PageResponse<Post> posts = postService.searchPosts(keyword, page, size, sortBy);

		return ResponseEntity.ok(ApiResponse.success(posts));
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable("id") Long id) {
		postService.deletePost(id);
	}

	@PutMapping("/restore/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ApiResponse<?>> restore(@PathVariable("id") Long id) {

		postService.restorePost(id);

		return ResponseEntity.ok(ApiResponse.success("Post restored"));
	}

	@PostMapping(value = "/createNew", consumes = "multipart/form-data")
	public ResponseEntity<ApiResponse<Post>> create(@RequestParam String title, @RequestParam String content,
			@RequestParam String status, @RequestParam(required = false) MultipartFile image) {

		String imageName = null;

		if (image != null) {
			imageName = fileStorageService.storeFile(image);
		}

		PostRequest request = new PostRequest();
		request.setTitle(title);
		request.setContent(content);
		request.setStatus(status);

		Post post = postService.createPost(request, imageName);

		return ResponseEntity.ok(ApiResponse.success(post));
	}
	@GetMapping("/trending")
	public ResponseEntity<ApiResponse<List<Post>>> getTrendingPosts() {

	    List<Post> posts = postService.getTrendingPosts();

	    return ResponseEntity.ok(ApiResponse.success(posts));
	}
	@GetMapping("/following")
	public ResponseEntity<?> getFollowingPosts() {

	    return ResponseEntity.ok(
	            postService.getFollowingPosts()
	    );
	}
}
