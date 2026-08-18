package org.nelson.orderapp.mapper;
import org.nelson.orderapp.data.model.Order;
import org.nelson.orderapp.data.model.OrderItem;
import org.nelson.orderapp.dto.response.OrderItemResponse;
import org.nelson.orderapp.dto.response.OrderResponse;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;


@Component
public class OrderMapper {
    public OrderItemResponse toItemResponse(OrderItem item) {
        OrderItemResponse response = new OrderItemResponse();
        response.setProductId(item.getProductId());
        response.setProductName(item.getProductName());
        response.setQuantity(item.getQuantity());
        response.setPrice(item.getUnitPrice());
        response.setSubTotal(item.getSubTotal());
        return response;
    }

    public OrderResponse toOrderResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getOrderId());
        response.setUserId(order.getUserId());
        response.setUserName(order.getUserName());
        response.setUserEmail(order.getUserEmail());
        response.setStatus(order.getStatus());
        response.setTotalPrice(order.getTotalPrice());
        response.setDeliveryAddress(order.getDeliveryAddress());
        response.setCreatedAt(order.getCreatedAt());
        response.setUpdatedAt(order.getUpdatedAt());
        response.setItems(
                order.getItems()
                        .stream()
                        .map(this::toItemResponse)
                        .collect(Collectors.toList())

        );
        return response;

    }
}