package org.nelson.orderapp.data.repository;

import org.nelson.orderapp.data.model.Order;
import org.nelson.orderapp.enums.OrderStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends MongoRepository<Order, String> {
    List<Order> findByUserId(String userId);
    List<Order> findByStatus(OrderStatus status);
    Optional<Order> findByUserIdAndStatus(String userId, OrderStatus status);

    Optional<Order> findDraftByUser(String userId);

}
