package org.nelson.orderapp.Service;

import lombok.RequiredArgsConstructor;
import org.nelson.orderapp.config.PaystackConfig;
import org.nelson.orderapp.data.model.Order;
import org.nelson.orderapp.data.model.Payment;
import org.nelson.orderapp.data.model.User;
import org.nelson.orderapp.data.repository.OrderRepository;
import org.nelson.orderapp.data.repository.PaymentRepository;
import org.nelson.orderapp.data.repository.UserRepository;
import org.nelson.orderapp.dto.request.InitializePaymentRequest;
import org.nelson.orderapp.dto.response.PaymentResponse;
import org.nelson.orderapp.dto.response.PaystackInitResponse;
import org.nelson.orderapp.dto.response.PaystackVerifyResponse;
import org.nelson.orderapp.enums.OrderStatus;
import org.nelson.orderapp.enums.PaymentStatus;
import org.nelson.orderapp.exception.OrderNotFoundException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final OrderService orderService;
    private final PaystackConfig paystackConfig;
    private final UserRepository userRepository;

    private WebClient getWebClient() {
        return WebClient.builder()
                .baseUrl(paystackConfig.getBaseUrl())
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + paystackConfig.getSecretKey())
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public PaymentResponse initializePayment(String userEmail, InitializePaymentRequest request) {
        User user = userRepository.findByUserEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new OrderNotFoundException("Order not found"));

        if (!order.getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Unauthorized");
        }

        if (order.getStatus() != OrderStatus.PLACED) {
            throw new RuntimeException("Order must be placed before payment");
        }

        Map<String, Object> body = new HashMap<>();
        body.put("email", order.getUserEmail());
        body.put("amount", order.getTotalPrice().multiply(BigDecimal.valueOf(100)).longValue());
        body.put("callback_url", request.getCallbackUrl());
        body.put("metadata", Map.of("order_id", order.getOrderId()));

        PaystackInitResponse paystackInitResponse = getWebClient()
                .post()
                .uri("/transaction/initialize")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(PaystackInitResponse.class)
                .block();

        if (paystackInitResponse == null || !paystackInitResponse.isStatus()) {
            throw new RuntimeException("Payment initialization failed");
        }

        Payment payment = new Payment();
        payment.setOrderId(order.getOrderId());
        payment.setUserId(user.getUserId());
        payment.setUserEmail(order.getUserEmail());
        payment.setAmount(order.getTotalPrice());
        payment.setStatus(PaymentStatus.PENDING);
        payment.setReference(paystackInitResponse.getData().getReference());
        payment.setAuthorizationUrl(paystackInitResponse.getData().getAuthorizationUrl()); 
        payment.setCreatedAt(LocalDateTime.now());

        Payment saved = paymentRepository.save(payment);

        PaymentResponse paymentResponse = new PaymentResponse();
        paymentResponse.setPaymentId(saved.getPaymentId());
        paymentResponse.setOrderId(saved.getOrderId());
        paymentResponse.setReference(saved.getReference());
        paymentResponse.setAuthorizationUrl(saved.getAuthorizationUrl());
        paymentResponse.setAmount(saved.getAmount());
        paymentResponse.setStatus(saved.getStatus().name());
        paymentResponse.setMessages("Payment initialized — redirect user to authorizationUrl");
        return paymentResponse;
    }

    public void verifyPayment(String reference) {
        PaystackVerifyResponse paystackResponse = getWebClient()
                .get()
                .uri("/transaction/verify/" + reference)
                .retrieve()
                .bodyToMono(PaystackVerifyResponse.class)
                .block();

        if (paystackResponse == null || !paystackResponse.isStatus()) {
            throw new RuntimeException("Payment verification failed");
        }

        Payment payment = paymentRepository.findByReference(reference)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        String paystackStatus = paystackResponse.getData().getStatus();

        if (paystackStatus.equals("success")) {
            payment.setStatus(PaymentStatus.SUCCESS);
            payment.setUpdatedAt(LocalDateTime.now());
            paymentRepository.save(payment);
            orderService.updateOrderStatus(payment.getOrderId(), OrderStatus.CONFIRMED);
        } else {
            payment.setStatus(PaymentStatus.FAILED);
            payment.setUpdatedAt(LocalDateTime.now());
            paymentRepository.save(payment);
        }
    }
}