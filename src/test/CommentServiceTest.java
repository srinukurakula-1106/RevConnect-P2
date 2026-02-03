package com.example.revconnect;

import com.example.revconnect.Models.*;
import com.example.revconnect.Repository.CommentRepository;
import com.example.revconnect.Service.CommentService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;

import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class CommentServiceTest {

    @Mock
    private CommentRepository commentRepository;

    @InjectMocks
    private CommentService commentService;

    @Test
    void testAddComment() {
        User user = new User("srinu", "s@gmail.com", "123");
        Post post = new Post("hello", "#java", user);

        Comment comment = new Comment("Nice", user, post);

        commentService.addComment(comment);

        verify(commentRepository).save(comment);
    }
}
