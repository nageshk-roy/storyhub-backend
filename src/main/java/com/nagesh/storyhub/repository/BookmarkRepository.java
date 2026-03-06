package com.nagesh.storyhub.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nagesh.storyhub.model.Bookmark;
import com.nagesh.storyhub.model.Post;
import com.nagesh.storyhub.model.UserModel;
@Repository
public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {

    Optional<Bookmark> findByUserAndPost(UserModel user, Post post);

    List<Bookmark> findByUser(UserModel user);
}
