package org.nelson.orderapp.controller;

import lombok.RequiredArgsConstructor;
import org.nelson.orderapp.Service.PaymentService;
import org.nelson.orderapp.dto.request.InitializePaymentRequest;
import org.nelson.orderapp.dto.response.PaymentResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import static java.lang.System.out;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/initialize")
    public ResponseEntity<PaymentResponse> initializePayment(@AuthenticationPrincipal UserDetails userDetails,
                                                             @RequestBody InitializePaymentRequest request){
        return ResponseEntity.ok(paymentService.initializePayment(userDetails.getUsername(), request));
    }

    @PostMapping("/webhook")
    public ResponseEntity<Void> webhook(@RequestBody Map<String, Object> payload){
        String event = (String) payload.get("event");

        if("charge.success".equals(event)){
            Map<String,Object> data = (Map<String, Object>) payload.get("data");
            String reference = (String) data.get("reference");
            paymentService.verifyPayment(reference);
        }
        return ResponseEntity.ok().build();
    }
}
