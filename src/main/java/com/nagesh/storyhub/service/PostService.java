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
import com.nagesh.storyhub.model.Follow;
import com.nagesh.storyhub.repository.PostRepository;
import com.nagesh.storyhub.repository.UserRepository;
import com.nagesh.storyhub.repository.FollowRepository;

@Service
public class PostService {

    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final FollowRepository followRepository;

    public PostService(UserRepository userRepository,
                       PostRepository postRepository,
                       FollowRepository followRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
        this.followRepository = followRepository;
    }

    public Post createPost(PostRequest request) {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        UserModel author = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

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

        List<String> coverImages = postPage.getContent()
                .stream()
                .map(Post::getCoverImage)
                .toList();

        return new PageResponse<>(
                postPage.getContent(),
                postPage.getNumber(),
                postPage.getSize(),
                postPage.getTotalElements(),
                postPage.getTotalPages(),
                coverImages
        );
    }

    public PageResponse<Post> searchPosts(String keyword, int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());

        Page<Post> postPage = postRepository.searchPosts(keyword, pageable);
        List<String> coverImages = postPage.getContent()
                .stream()
                .map(Post::getCoverImage)
                .toList();

        return new PageResponse<>(
                postPage.getContent(),
                postPage.getNumber(),
                postPage.getSize(),
                postPage.getTotalElements(),
                postPage.getTotalPages(),
                coverImages
        );
    }

    public void deletePost(Long id) {

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        post.setDeleted(true);

        postRepository.save(post);
    }

    public void restorePost(Long id) {

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        post.setDeleted(false);

        postRepository.save(post);
    }

    public Post getPostInfo(Long id) {

        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
    }

    public Post createPost(PostRequest request, String imageName) {

        Post post = new Post();
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setStatus(request.getStatus());
        post.setAuthor(user);
        if(imageName != null){
            post.setCoverImage("/uploads/" + imageName);
        }

        return postRepository.save(post);
    }
    public Post getPostById(Long id) {

        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
    }

    public List<Post> getTrendingPosts() {

        return postRepository.findTop10ByDeletedFalseOrderByViewsDesc();
    }

    public List<Post> getFollowingPosts() {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Follow> follows = followRepository.findByFollower(user);

        List<UserModel> creators = follows
                .stream()
                .map(Follow::getCreator)
                .toList();

        return postRepository.findByAuthorIn(creators);
    }
}