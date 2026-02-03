package com.example.revconnect;

import com.example.revconnect.Models.*;
import com.example.revconnect.Repository.*;
import com.example.revconnect.Service.LikeService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;

import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class LikeServiceTest {

    @Mock
    private LikeRepository likeRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private PostRepository postRepository;

    @InjectMocks
    private LikeService likeService;

    @Test
    void testLikePost() {
        User user = new User("u", "e", "p");
        Post post = new Post("hi", "#tag", user);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(postRepository.findById(1L)).thenReturn(Optional.of(post));
        when(likeRepository.existsByUserIdAndPostId(1L, 1L))
                .thenReturn(false);

        likeService.likePost(1L, 1L);

        verify(likeRepository, times(1)).save(any());
    }
}
