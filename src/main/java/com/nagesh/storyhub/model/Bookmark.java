package com.nagesh.storyhub.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "bookmarks", uniqueConstraints = @UniqueConstraint(columnNames = { "user_id", "post_id" }))
public class Bookmark extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	@JsonIgnore
	private UserModel user;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "post_id")
	@JsonIgnore
	private Post post;

	public Bookmark() {
	}

	public Bookmark(UserModel user, Post post) {
		this.user = user;
		this.post = post;
	}

	public Long getId() {
		return id;
	}

	public UserModel getUser() {
		return user;
	}

	public Post getPost() {
		return post;
	}

	public void setUser(UserModel user) {
		this.user = user;
	}

	public void setPost(Post post) {
		this.post = post;
	}
}
