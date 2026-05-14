package org.nelson.orderapp.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
        private String userName;
        private String userEmail;
        private String password;
        private String phoneNumber;
        private String address;

}
