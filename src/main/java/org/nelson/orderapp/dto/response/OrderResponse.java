package org.nelson.orderapp.dto.response;

import lombok.Getter;
import lombok.Setter;
import org.nelson.orderapp.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


@Getter
@Setter
public class OrderResponse {
    private String orderId;
    private String userId;
    private String userName;
    private String userEmail;
    private OrderStatus status;
    private List<OrderItemResponse> items;
    private BigDecimal totalPrice;
    private String deliveryAddress;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
