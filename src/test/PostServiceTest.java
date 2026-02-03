package com.example.revconnect;

import com.example.revconnect.Models.Post;
import com.example.revconnect.Models.User;
import com.example.revconnect.Repository.PostRepository;
import com.example.revconnect.Service.PostService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;

    @InjectMocks
    private PostService postService;

    @Test
    void testCreatePost() {
        User user = new User("srinu", "s@gmail.com", "123");
        Post post = new Post("Hello World", "#java", user);

        when(postRepository.save(post)).thenReturn(post);

        Post saved = postService.createPost(post);

        assertEquals("Hello World", saved.getContent());
    }

    @Test
    void testGetUserPosts() {
        when(postRepository.findByUserId(1L))
                .thenReturn(List.of());

        List<Post> posts = postService.getUserPosts(1L);

        assertNotNull(posts);
    }
}
