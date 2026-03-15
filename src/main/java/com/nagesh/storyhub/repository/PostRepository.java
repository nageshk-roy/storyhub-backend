package com.nagesh.storyhub.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nagesh.storyhub.model.Follow;
import com.nagesh.storyhub.model.Post;
import com.nagesh.storyhub.model.UserModel;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
	Page<Post> findByStatus(String status, Pageable pageable);

	@Query("""
			SELECT p FROM Post p
			WHERE p.status = 'PUBLISHED'
			AND p.deleted = false
			AND (
			    LOWER(p.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
			    OR LOWER(p.content) LIKE LOWER(CONCAT('%', :keyword, '%'))
			)
			""")
	Page<Post> searchPosts(@Param("keyword") String keyword, Pageable pageable);

	Page<Post> findByStatusAndDeletedFalse(String status, Pageable pageable);

	List<Post> findByAuthor(UserModel author);
	
	List<Post> findByAuthorAndDeletedFalse(UserModel user);

	@Query("SELECT p FROM Post p WHERE p.deleted = false ORDER BY p.views DESC")
	List<Post> findTrendingPosts(Pageable pageable);
	
	List<Post> findTop10ByDeletedFalseOrderByViewsDesc();
	
	List<Post> findByAuthorIn(List<UserModel> authors);	
}