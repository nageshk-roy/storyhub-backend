package com.nagesh.storyhub.dto;

public class CommentRequest {

    private Long postId;
    private String content;
    private Long parentId;

    public Long getPostId() { return postId; }

    public void setPostId(Long postId) { this.postId = postId; }

    public String getContent() { return content; }

    public void setContent(String content) { this.content = content; }

    public Long getParentId() { return parentId; }

    public void setParentId(Long parentId) { this.parentId = parentId; }
}