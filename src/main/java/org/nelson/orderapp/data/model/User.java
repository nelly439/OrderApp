package org.nelson.orderapp.data.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.RequiredArgsConstructor;


@Data
@RequiredArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue
    private Long userId;

    private String name;
    private String password;
    private String address;
    private String email;

    public User(String name, String password){
        this.name = name;
        this.password = password;
    }


    public User(String name, String password, String email) {
        this.name = name;
        this.password = password;
        this.email = email;

    }

}
