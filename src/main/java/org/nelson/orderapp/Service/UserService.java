package org.nelson.orderapp.Service;

import lombok.RequiredArgsConstructor;
import org.nelson.orderapp.data.model.User;
import org.nelson.orderapp.data.repository.UserRepository;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User login(String name, String password) {
        return userRepository.findByNameAndPassword(name, password)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
    }

    public User register(String name, String password, String email) {
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if(password == null || password.isBlank()){
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        User user = new User(name, password, email);
        return  userRepository.save(user);
    }
}