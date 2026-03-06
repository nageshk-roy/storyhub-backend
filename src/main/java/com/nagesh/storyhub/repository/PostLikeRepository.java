package com.nagesh.storyhub.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nagesh.storyhub.model.Post;
import com.nagesh.storyhub.model.PostLike;
import com.nagesh.storyhub.model.UserModel;
@Repository
public interface PostLikeRepository extends JpaRepository<PostLike, Long> {

	Optional<PostLike> findByUserAndPost(UserModel user, Post post);

	long countByPost(Post post);

}