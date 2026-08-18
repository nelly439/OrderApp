package org.nelson.orderapp.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InitializePaymentRequest {
    private String orderId;
    private String callbackUrl;
}
