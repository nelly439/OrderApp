package org.nelson.orderapp.data.model;

import lombok.Data;
import org.nelson.orderapp.enums.PaymentStatus;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Document(collection = "payments")
public class Payment {
    @Id
    private String paymentId;
    private String orderId;
    private String userId;
    private String userEmail;
    private BigDecimal amount;
    private PaymentStatus status;
    private String reference;
    private String authorizationUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
