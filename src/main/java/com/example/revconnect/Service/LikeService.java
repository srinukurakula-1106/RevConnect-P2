package com.example.revconnect.Service;

import com.example.revconnect.Models.Like;
import com.example.revconnect.Models.Post;
import com.example.revconnect.Models.User;

import com.example.revconnect.Repository.LikeRepository;
import com.example.revconnect.Repository.PostRepository;
import com.example.revconnect.Repository.UserRepository;

import org.springframework.stereotype.Service;


@Service
public class LikeService {

    private final LikeRepository likeRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public LikeService(LikeRepository likeRepository,
                       UserRepository userRepository,
                       PostRepository postRepository) {
        this.likeRepository = likeRepository;
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    // Like post
    public void likePost(Long userId, Long postId) {

        if (likeRepository.existsByUserIdAndPostId(userId, postId)) {
            return;
        }

        User user = userRepository.findById(userId).orElse(null);
        Post post = postRepository.findById(postId).orElse(null);

        if (user != null && post != null) {
            likeRepository.save(new Like(user, post));
        }
    }

    // Unlike
    public void unlikePost(Long userId, Long postId) {
        likeRepository.deleteByUserIdAndPostId(userId, postId);
    }

    // Count likes
    public long getLikeCount(Long postId) {
        return likeRepository.countByPostId(postId);
    }
}
