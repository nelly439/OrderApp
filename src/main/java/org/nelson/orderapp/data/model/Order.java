package org.nelson.orderapp.data.model;

import lombok.Data;
import org.nelson.orderapp.enums.OrderStatus;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Document(collection = "orders")
public class Order {
    @Id
    private String orderId;
    private String userId;
    private String userName;
    private String userEmail;
    private List<OrderItem> items;
    private OrderStatus status;
    private BigDecimal totalPrice;
    private String deliveryAddress;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
