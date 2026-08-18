package org.nelson.orderapp.data.repository;

import org.nelson.orderapp.data.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByUserEmail(String userEmail);
    Optional<User> findByUserName(String userName);
    boolean existsByUserEmail(String userEmail);
    boolean existsByUserName(String userName);
}
