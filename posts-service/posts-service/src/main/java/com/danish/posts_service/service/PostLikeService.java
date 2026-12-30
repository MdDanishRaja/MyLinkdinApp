package com.danish.posts_service.service;

import com.danish.posts_service.entity.PostLike;
import com.danish.posts_service.exception.BadRequestException;
import com.danish.posts_service.repository.PostLikeRepository;
import com.danish.posts_service.repository.PostRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Slf4j
public class PostLikeService {

    private final PostLikeRepository postLikeRepository;
    private final PostRepository postRepository;

    public void likePost(Long postId, Long userId) {
        log.info("Attempting to like the post with id: {}",postId);
        boolean exists = postRepository.existsById(postId);
        if (!exists) throw new RuntimeException("Post not found with id: {}" + postId);

        boolean alreadyLiked = postLikeRepository.existsByUserIdAndPostId(postId, userId);
        if(alreadyLiked) throw new BadRequestException("Cannot unlike the same post again.");

        PostLike postLike = new PostLike();
        postLike.setPostId(postId);
        postLike.setUserId(userId);
        postLikeRepository.save(postLike);
        log.info("Liked post with id: {}",postId);
    }

    @Transactional
    public void unLikePost(Long postId, Long  userId) {
        log.info("Attempting to unlike the post with id: {}",postId);
        boolean exists = postRepository.existsById(postId);
        if (!exists) throw new RuntimeException("Post not found with id: {}" + postId);
        boolean alreadyLiked = postLikeRepository.existsByUserIdAndPostId(postId, userId);
        if(!alreadyLiked) throw new BadRequestException("Cannot unlike the same post which is not liked.");

        postLikeRepository.deleteByUserIdAndPostId(userId, postId);
        log.info("Unliked post with id: {}",postId);
    }
}
