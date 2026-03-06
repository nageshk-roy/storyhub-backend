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
@Table(
    name = "user_follow",
    uniqueConstraints = @UniqueConstraint(columnNames = {"follower_id","following_id"})
)
public class Follow extends BaseEntity {

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public UserModel getFollower() {
		return follower;
	}

	public void setFollower(UserModel follower) {
		this.follower = follower;
	}

	public UserModel getFollowing() {
		return following;
	}

	public void setFollowing(UserModel following) {
		this.following = following;
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // who follows
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "follower_id")
    @JsonIgnore
    private UserModel follower;

    // who is being followed
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "following_id")
    @JsonIgnore
    private UserModel following;
}