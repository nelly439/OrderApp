package org.nelson.orderapp.dto.response;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {
    private String id;
    private String userName;
    private String userEmail;
    private String phoneNumber;
    private String address;
    private String role;
}
