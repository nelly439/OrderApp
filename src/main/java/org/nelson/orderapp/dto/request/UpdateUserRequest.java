package org.nelson.orderapp.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserRequest {
    private String userName;
    private String phoneNumber;
    private String address;
}
