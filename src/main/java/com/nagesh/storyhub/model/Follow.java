package com.nagesh.storyhub.model;

import jakarta.persistence.*;

@Entity
@Table(name = "follows")
public class Follow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // follower
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "follower_id")
    private UserModel follower;

    // creator being followed
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_id")
    private UserModel creator;

    public Long getId() {
        return id;
    }

    public UserModel getFollower() {
        return follower;
    }

    public UserModel getCreator() {
        return creator;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFollower(UserModel follower) {
        this.follower = follower;
    }

    public void setCreator(UserModel creator) {
        this.creator = creator;
    }
}