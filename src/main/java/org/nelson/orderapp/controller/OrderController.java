package org.nelson.orderapp.controller;


import lombok.RequiredArgsConstructor;
import org.nelson.orderapp.Service.OrderService;
import org.nelson.orderapp.dto.request.AddItemRequest;
import org.nelson.orderapp.dto.request.CheckoutRequest;
import org.nelson.orderapp.dto.response.OrderResponse;
import org.nelson.orderapp.enums.OrderStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/items")
    public ResponseEntity<OrderResponse> addItem(@AuthenticationPrincipal UserDetails userDetails, @RequestBody AddItemRequest request) {
        return ResponseEntity.ok(orderService.addItem(userDetails.getUsername(), request));
    }

    @GetMapping("/cart")
    public ResponseEntity<OrderResponse> getCart(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(orderService.getDraftOrder(userDetails.getUsername()));
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<OrderResponse> deleteItem(@AuthenticationPrincipal UserDetails userDetails, @PathVariable String productId) {
        return ResponseEntity.ok(orderService.removeItem(userDetails.getUsername(), productId));
    }

    @PostMapping("/checkout")
    public ResponseEntity<OrderResponse> checkout(@AuthenticationPrincipal UserDetails userDetails,
                                                  @RequestBody CheckoutRequest request) {
        return ResponseEntity.ok(orderService.checkout(userDetails.getUsername(), request));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getUserOrders(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(orderService.getUserOrders(userDetails.getUsername()));
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable String orderId) {
        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }

    @PostMapping("/{orderId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<OrderResponse> updateOrderStatus(@PathVariable String orderId, @RequestParam OrderStatus orderStatus) {
        return ResponseEntity.ok(orderService.updateOrderStatus(orderId, orderStatus));
    }
}