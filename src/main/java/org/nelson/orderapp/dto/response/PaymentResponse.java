package org.nelson.orderapp.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PaymentResponse {
    private String PaymentId;
    private String orderId;
    private String reference;
    private BigDecimal amount;
    private String authorizationUrl;
    private String status;
    private String messages;
}
