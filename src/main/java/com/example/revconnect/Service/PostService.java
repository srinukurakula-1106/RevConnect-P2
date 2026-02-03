package com.example.revconnect.Service;

import com.example.revconnect.Models.Post;
import com.example.revconnect.Repository.PostRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // Create post
    public Post createPost(Post post) {
        return postRepository.save(post);
    }

    // Update post
    public Post updatePost(Post post) {
        return postRepository.save(post);
    }

    // Delete post
    public void deletePost(Long postId) {
        postRepository.deleteById(postId);
    }

    // View my posts
    public List<Post> getUserPosts(Long userId) {
        return postRepository.findByUserId(userId);
    }

    // Get single post
    public Post getPostById(Long postId) {
        return postRepository.findById(postId).orElse(null);
    }

    // Search hashtag
    public List<Post> searchByHashtag(String hashtag) {
        return postRepository.findByHashtagsContaining(hashtag);
    }
}
