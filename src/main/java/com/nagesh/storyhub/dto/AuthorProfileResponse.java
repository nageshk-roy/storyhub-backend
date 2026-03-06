package com.nagesh.storyhub.dto;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class AuthorProfileResponse {

    private Long userId;
    private String name;
    private String email;
    private String bio;

    private long followers;
    private long following;
    private long totalLikes;

    @JsonIgnore
    private List<PostSummary> posts;

    public AuthorProfileResponse() {}

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public long getFollowers() {
        return followers;
    }

    public void setFollowers(long followers) {
        this.followers = followers;
    }

    public long getFollowing() {
        return following;
    }

    public void setFollowing(long following) {
        this.following = following;
    }

    public long getTotalLikes() {
        return totalLikes;
    }

    public void setTotalLikes(long totalLikes) {
        this.totalLikes = totalLikes;
    }

    public List<PostSummary> getPosts() {
        return posts;
    }

    public void setPosts(List<PostSummary> posts) {
        this.posts = posts;
    }
}