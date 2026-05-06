package org.nelson.orderapp.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderItemResponse {
    private String productId;
    private String productName;
    private BigDecimal price;
    private int quantity;
    private BigDecimal subTotal;
}
