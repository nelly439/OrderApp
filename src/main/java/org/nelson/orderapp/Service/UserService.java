package org.nelson.orderapp.Service;

import com.mongodb.internal.bulk.UpdateRequest;
import lombok.RequiredArgsConstructor;
import org.nelson.orderapp.data.model.User;
import org.nelson.orderapp.data.repository.UserRepository;
import org.nelson.orderapp.dto.request.UpdateUserRequest;
import org.nelson.orderapp.dto.response.UserResponse;
import org.nelson.orderapp.exception.UserNotFoundException;
import org.nelson.orderapp.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;


    public UserResponse getUserById(String userId){
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new UserNotFoundException("User not found"));
        return userMapper.toResponse(user);
    }

    public UserResponse updateUser(String userId, UpdateUserRequest request){
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new UserNotFoundException("User not found"));

        user.setUserName(request.getUserName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setAddress(request.getAddress());
        return userMapper.toResponse(userRepository.save(user));
    }

    public void deleteUserById(String userId){
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new UserNotFoundException("User not found"));
        userRepository.delete(user);
    }

}