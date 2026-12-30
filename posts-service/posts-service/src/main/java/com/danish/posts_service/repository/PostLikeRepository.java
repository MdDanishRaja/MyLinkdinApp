package com.danish.posts_service.repository;

import com.danish.posts_service.entity.PostLike;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostLikeRepository extends JpaRepository<PostLike, Long> {

    boolean existsByUserIdAndPostId(Long postId, Long userId);

    void deleteByUserIdAndPostId(Long userId, Long postId);
}
