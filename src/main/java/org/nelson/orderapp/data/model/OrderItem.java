package org.nelson.orderapp.data.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderItem {
    private String productId;
    private String productName;
    private int quantity;
    private BigDecimal price;
    private BigDecimal subTotal;

}
