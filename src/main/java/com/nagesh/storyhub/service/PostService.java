package com.nagesh.storyhub.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.nagesh.storyhub.dto.PostRequest;
import com.nagesh.storyhub.model.PageResponse;
import com.nagesh.storyhub.model.Post;
import com.nagesh.storyhub.model.UserModel;
import com.nagesh.storyhub.repository.PostRepository;
import com.nagesh.storyhub.repository.UserRepository;

@Service
public class PostService {

	private final UserRepository userRepository;
	private final PostRepository postRepository;

	public PostService(UserRepository userRepository, PostRepository postRepository) {
		this.userRepository = userRepository;
		this.postRepository = postRepository;
	}

	public Post createPost(PostRequest request) {

		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		System.out.println("PostService::::" + email);
		UserModel author = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
		/*
		 * UserModel author = new UserModel(); author.setPassword("N@gesh@roy06");
		 * author.setName("Dummy User"); author.setEmail("dummy@gmail.com");
		 * author.setRole(Role.USER); author = userRepository.save(author);
		 */
		Post post = new Post();
		post.setAuthor(author);
		post.setTitle(request.getTitle());
		post.setContent(request.getContent());
		post.setStatus(request.getStatus());

		return postRepository.save(post);
	}

	public PageResponse<Post> getPublishedPosts(int page, int size, String sortBy) {

		Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());

		Page<Post> postPage = postRepository.findByStatusAndDeletedFalse("PUBLISHED", pageable);

		return new PageResponse<>(postPage.getContent(), postPage.getNumber(), postPage.getSize(),
				postPage.getTotalElements(), postPage.getTotalPages());
	}

	public PageResponse<Post> searchPosts(String keyword, int page, int size, String sortBy) {

		Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());

		Page<Post> postPage = postRepository.searchPosts(keyword, pageable);

		return new PageResponse<>(postPage.getContent(), postPage.getNumber(), postPage.getSize(),
				postPage.getTotalElements(), postPage.getTotalPages());
	}

	public void deletePost(Long id) {

		Post post = postRepository.findById(id).orElseThrow(() -> new RuntimeException("Post not found"));

		post.setDeleted(true);

		postRepository.save(post);
	}

	public void restorePost(Long id) {

		Post post = postRepository.findById(id).orElseThrow(() -> new RuntimeException("Post not found"));

		post.setDeleted(false);

		postRepository.save(post);
	}

	public Post createPost(PostRequest request, String imageName) {

		String email = SecurityContextHolder.getContext().getAuthentication().getName();

		UserModel author = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		Post post = new Post();
		post.setTitle(request.getTitle());
		post.setContent(request.getContent());
		post.setStatus(request.getStatus());
		post.setCoverImage(imageName);
		post.setAuthor(author);

		return postRepository.save(post);
	}

	public Post getPostById(Long id) {

		Post post = postRepository.findById(id).orElseThrow(() -> new RuntimeException("Post not found"));

		// increase view count
		post.setViews(post.getViews() + 1);

		postRepository.save(post);

		return post;
	}

	public List<Post> getTrendingPosts() {

		Pageable pageable = PageRequest.of(0, 10);

		return postRepository.findTrendingPosts(pageable);
	}
}
