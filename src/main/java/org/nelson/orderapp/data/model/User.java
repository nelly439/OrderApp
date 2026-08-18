package org.nelson.orderapp.data.model;

import lombok.Data;
import org.nelson.orderapp.enums.UserRole;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Document(collection = "users")
public class User {
    @Id
    private String userId;
    private String userName;
    private String userEmail;
    private String password;
    private String phoneNumber;
    private String address;
    private UserRole role;
    private LocalDateTime createdAt;
}
