package org.nelson.orderapp.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class UpdateProductRequest {
    private String productName;
    private String category;
    private int quantity;
    private BigDecimal price;
    private String description;
    private boolean isAvailable;
}
