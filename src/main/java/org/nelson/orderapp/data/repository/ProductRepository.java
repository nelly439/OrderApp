package org.nelson.orderapp.data.repository;

import org.nelson.orderapp.data.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    List<Product> findByIsAvailableTrue();
    boolean existsByProductName(String productName);
    List<Product> findByCategory(String category);
    List<Product> findByProductNameContainingIgnoreCase(String keyword);
    List<Product> findByQuantityLessThan(int quantity);
}
