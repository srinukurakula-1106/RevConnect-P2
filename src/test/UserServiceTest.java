package com.example.revconnect;

import com.example.revconnect.Models.User;
import com.example.revconnect.Repository.UserRepository;
import com.example.revconnect.Service.UserService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class UserServiceTest {

    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserService userService;

    @Test
    void testLoginSuccess() {

        User user = new User("srinu", "srinu@gmail.com", "123");

        when(userRepository.findByEmail("srinu@gmail.com"))
                .thenReturn(Optional.of(user));

        User result = userService.login("srinu@gmail.com", "123");

        assertNotNull(result);
    }
}
