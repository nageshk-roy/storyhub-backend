package com.nagesh.storyhub.dto;


public class PostSummary {

	 private Long id;
	    private String title;
	    private String coverImage;
	    private Long authorId;
	    private String authorName;
	    private int views;

    public String getCoverImage() {
			return coverImage;
		}

		public void setCoverImage(String coverImage) {
			this.coverImage = coverImage;
		}

		public Long getAuthorId() {
			return authorId;
		}

		public void setAuthorId(Long authorId) {
			this.authorId = authorId;
		}

		public String getAuthorName() {
			return authorName;
		}

		public void setAuthorName(String authorName) {
			this.authorName = authorName;
		}

	public PostSummary(Long id, String title, String coverImage, Long authorId, String authorName, int views) {
			super();
			this.id = id;
			this.title = title;
			this.coverImage = coverImage;
			this.authorId = authorId;
			this.authorName = authorName;
			this.views = views;
		}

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