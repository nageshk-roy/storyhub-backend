package com.nagesh.storyhub.dto;

public class CommentResponse {

    private Long id;
    private String content;
    private String authorName;
    private Long postId;

    public CommentResponse() {}

    public CommentResponse(Long id, String content, String authorName, Long postId) {
        this.id = id;
        this.content = content;
        this.authorName = authorName;
        this.postId = postId;
    }

    public Long getId() { return id; }

    public String getContent() { return content; }

    public String getAuthorName() { return authorName; }

    public Long getPostId() { return postId; }

    public void setId(Long id) { this.id = id; }

    public void setContent(String content) { this.content = content; }

    public void setAuthorName(String authorName) { this.authorName = authorName; }

    public void setPostId(Long postId) { this.postId = postId; }
}