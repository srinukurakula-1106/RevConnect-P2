package com.example.revconnect.Service;




import com.example.revconnect.Models.User;
import com.example.revconnect.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;


@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // REGISTER
    public User register(User user) {
        return userRepository.save(user);
    }

    // LOGIN
    public User login(String email, String password) {

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isPresent()) {
            User user = optionalUser.get();

            if (user.getPassword().equals(password)) {
                return user;
            }
        }

        return null;
    }

    // FIND BY ID
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // SEARCH USERS
    public List<User> searchUsers(String keyword) {
        return userRepository.findByUsernameContaining(keyword);
    }

    // UPDATE PROFILE
    public User updateProfile(User user) {
        return userRepository.save(user);
    }
}
