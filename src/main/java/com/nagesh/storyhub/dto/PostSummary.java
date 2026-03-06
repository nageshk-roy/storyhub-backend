package com.nagesh.storyhub.dto;


public class PostSummary {

    private Long id;
    private String title;
    private int views;

    public PostSummary() {}

    public PostSummary(Long id, String title, int views) {
        this.id = id;
        this.title = title;
        this.views = views;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getViews() {
        return views;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setViews(int views) {
        this.views = views;
    }
}