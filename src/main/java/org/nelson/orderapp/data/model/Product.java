package org.nelson.orderapp.data.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Document(collection = "products")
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
