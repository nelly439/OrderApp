package org.nelson.orderapp.data.repository;

import org.nelson.orderapp.data.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface UserRepository extends JpaRepository<User, Long > {
    Optional<User> findById(String  userId);

    Optional <User> findByEmail(String email);

}









