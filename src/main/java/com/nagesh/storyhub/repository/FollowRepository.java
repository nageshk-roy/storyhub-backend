package com.nagesh.storyhub.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nagesh.storyhub.model.Follow;
import com.nagesh.storyhub.model.UserModel;
@Repository
public interface FollowRepository extends JpaRepository<Follow, Long> {

    Optional<Follow> findByFollowerAndFollowing(UserModel follower, UserModel following);

    long countByFollowing(UserModel following);

    long countByFollower(UserModel follower);

}
