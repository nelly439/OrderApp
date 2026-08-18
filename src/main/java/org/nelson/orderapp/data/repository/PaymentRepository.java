package org.nelson.orderapp.data.repository;

import org.nelson.orderapp.data.model.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository extends MongoRepository<Payment, String> {


    Optional<Payment> findByReference(String reference);
    Optional<Payment> findByOrderId(String orderId);
}
