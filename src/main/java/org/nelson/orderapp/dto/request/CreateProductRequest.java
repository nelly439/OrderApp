package org.nelson.orderapp.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreateProductRequest {
    private String productName;
    private String category;
    private String description;
    private BigDecimal price;
    private int quantity;

}
