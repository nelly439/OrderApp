package org.nelson.orderapp.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddItemRequest {
    private String productId;
    private int quantity;
}
