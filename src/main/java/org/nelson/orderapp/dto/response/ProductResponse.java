package org.nelson.orderapp.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductResponse {
    private String productId;

    private String productName;
    private BigDecimal price;
    private String description;
    private String category;
    private int quantity;
    private boolean isAvailable;
}
