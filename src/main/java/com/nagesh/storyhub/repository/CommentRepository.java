package com.nagesh.storyhub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nagesh.storyhub.model.Comment;
import com.nagesh.storyhub.model.Post;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByPostAndParentIsNullAndDeletedFalse(Post post);

}