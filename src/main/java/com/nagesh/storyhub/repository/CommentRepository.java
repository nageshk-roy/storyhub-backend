package com.nagesh.storyhub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nagesh.storyhub.model.Comment;
import com.nagesh.storyhub.model.Post;
@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByPostAndParentIsNullAndDeletedFalse(Post post);

    List<Comment> findByParentAndDeletedFalse(Comment parent);
}
