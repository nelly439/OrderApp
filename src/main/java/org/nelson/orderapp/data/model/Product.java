package org.nelson.orderapp.data.model;

import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class Product {
    @Id
    private String productId;

    private String productName;
    private String description;
    private BigDecimal price;
    private String category;
    private int quantity;
    private boolean isAvailable;
    private LocalDateTime createdAt;

}
