package org.nelson.orderapp.mapper;

import lombok.Getter;
import lombok.Setter;
import org.nelson.orderapp.data.model.User;
import org.nelson.orderapp.dto.response.UserResponse;
import org.springframework.stereotype.Component;


@Component

public class UserMapper {
    public UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getUserId());
        response.setUserName(user.getUserName());
        response.setUserEmail(user.getUserEmail());
        response.setPhoneNumber(user.getPhoneNumber());
        response.setAddress(user.getAddress());
        response.setRole(user.getRole().name());
        return response;
    }
}
