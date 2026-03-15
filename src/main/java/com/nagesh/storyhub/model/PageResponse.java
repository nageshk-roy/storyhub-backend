package com.nagesh.storyhub.model;

import java.util.List;

public class PageResponse<T> {

    private List<T> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;

    // Default constructor
    public PageResponse() {
    }

    // All arguments constructor
    public PageResponse(List<T> content,
                        int pageNumber,
                        int pageSize,
                        long totalElements,
                        int totalPages, List<String> coverImages) {

        this.content = content;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.coverImages=coverImages;
    }

    // Getters & Setters

    public List<T> getContent() {
        return content;
    }

    public void setContent(List<T> content) {
        this.content = content;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(long totalElements) {
        this.totalElements = totalElements;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }
    private List<String> coverImages;

	public List<String> getCoverImages() {
		return coverImages;
	}

	public void setCoverImages(List<String> coverImages) {
		this.coverImages = coverImages;
	}

	
}
