package com.nagesh.storyhub.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nagesh.storyhub.model.Follow;
import com.nagesh.storyhub.model.UserModel;

public interface FollowRepository extends JpaRepository<Follow, Long> {

    Optional<Follow> findByFollowerAndCreator(UserModel follower, UserModel creator);

    long countByCreator(UserModel creator);

	long countByFollower(UserModel user);
	
	List<Follow> findByFollower(UserModel follower);

	

}