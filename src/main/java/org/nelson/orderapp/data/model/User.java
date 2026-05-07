package org.nelson.orderapp.data.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.nelson.orderapp.enums.UserRole;

import java.time.LocalDateTime;


@Getter
@Setter
@RequiredArgsConstructor
@Entity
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
