package com.nagesh.storyhub.service;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.nagesh.storyhub.model.Bookmark;
import com.nagesh.storyhub.model.Post;
import com.nagesh.storyhub.model.UserModel;
import com.nagesh.storyhub.repository.BookmarkRepository;
import com.nagesh.storyhub.repository.PostRepository;
import com.nagesh.storyhub.repository.UserRepository;

@Service
public class BookmarkService {

	private final BookmarkRepository bookmarkRepository;
	private final PostRepository postRepository;
	private final UserRepository userRepository;

	public BookmarkService(BookmarkRepository bookmarkRepository, PostRepository postRepository,
			UserRepository userRepository) {
		this.bookmarkRepository = bookmarkRepository;
		this.postRepository = postRepository;
		this.userRepository = userRepository;
	}

	public void toggleBookmark(Long postId) {

		String email = SecurityContextHolder.getContext().getAuthentication().getName();

		UserModel user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));

		var existing = bookmarkRepository.findByUserAndPost(user, post);

		if (existing.isPresent()) {
			bookmarkRepository.delete(existing.get());
		} else {
			Bookmark bookmark = new Bookmark(user, post);
			bookmarkRepository.save(bookmark);
		}
	}

	public List<Bookmark> getUserBookmarks() {

		String email = SecurityContextHolder.getContext().getAuthentication().getName();

		UserModel user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		return bookmarkRepository.findByUser(user);
	}
}