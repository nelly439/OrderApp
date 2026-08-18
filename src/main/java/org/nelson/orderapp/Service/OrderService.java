package org.nelson.orderapp.Service;

import lombok.RequiredArgsConstructor;
import org.nelson.orderapp.data.model.Order;
import org.nelson.orderapp.data.model.OrderItem;
import org.nelson.orderapp.data.model.Product;
import org.nelson.orderapp.data.model.User;
import org.nelson.orderapp.data.repository.OrderRepository;
import org.nelson.orderapp.data.repository.ProductRepository;
import org.nelson.orderapp.data.repository.UserRepository;
import org.nelson.orderapp.dto.request.AddItemRequest;
import org.nelson.orderapp.dto.request.CheckoutRequest;
import org.nelson.orderapp.dto.response.OrderResponse;
import org.nelson.orderapp.enums.OrderStatus;
import org.nelson.orderapp.exception.*;
import org.nelson.orderapp.mapper.OrderMapper;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final ProductService productService;
    private final OrderMapper orderMapper;

    public Order createOrder(String userEmail){
        User user = userRepository.findByUserEmail(userEmail)
                .orElseThrow(()-> new UserNotFoundException("User not found"));

        Optional<Order> existing = orderRepository.findByUserIdAndStatus(user.getUserId(), OrderStatus.DRAFT);
        if (existing.isPresent()) {
            return existing.get();
        }

        Order order = new Order();
        order.setUserId(user.getUserId());
        order.setUserName(user.getUserName());
        order.setUserEmail(user.getUserEmail());
        order.setItems(new ArrayList<>());
        order.setStatus(OrderStatus.DRAFT);
        order.setTotalPrice(BigDecimal.ZERO);
        order.setCreatedAt(LocalDateTime.now());


        return orderRepository.save(order);
    }

    public OrderResponse addItem(String userEmail, AddItemRequest request){
        Order order = createOrder(userEmail);

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(()-> new ProductNotFoundException("Product not found "));

        if(!product.isAvailable()){
            throw new ProductNotFoundException("Product not available");
        }
        if(product.getQuantity() < request.getQuantity()){
            throw new OutOfStockException("Product out of stock");
        }
        Optional<OrderItem> items = order.getItems()
                .stream()
                .filter(i->i.getProductId().equals(request.getProductId()))
                .findFirst();

        if (items.isPresent()) {
            items.get().setQuantity(items.get().getQuantity() + request.getQuantity());
            items.get().setSubTotal(
                    items.get().getUnitPrice()
                            .multiply(BigDecimal.valueOf(items.get().getQuantity()))
            );
        }
        else{
            OrderItem item = new OrderItem();
            item.setProductId(request.getProductId());
            item.setProductName(product.getProductName());
            item.setQuantity(request.getQuantity());
            item.setUnitPrice(product.getPrice());
            item.setSubTotal(product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
            order.getItems().add(item);
        }
        order.setTotalPrice(
                order.getItems()
                .stream()
                .map(OrderItem::getSubTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add));

        order.setUpdatedAt(LocalDateTime.now());
        return orderMapper.toOrderResponse(orderRepository.save(order));
    }

    public OrderResponse removeItem(String userEmail, String productId){
        User user = userRepository.findByUserEmail(userEmail)
                .orElseThrow(()-> new UserNotFoundException("User not found"));
        Order order = orderRepository.findByUserIdAndStatus(user.getUserId(), OrderStatus.DRAFT)
                        .orElseThrow(()-> new ItemNotFoundException("Item not found"));

        order.getItems()
                .removeIf(i->i.getProductId().equals(productId));

        order.setTotalPrice(
                order.getItems()
                        .stream()
                        .map(OrderItem::getSubTotal)
                        .reduce(BigDecimal.ZERO, BigDecimal::add)

        );
        order.setUpdatedAt(LocalDateTime.now());
        return orderMapper.toOrderResponse(orderRepository.save(order));
    }

    public OrderResponse getDraftOrder(String userEmail){
        User user = userRepository.findByUserEmail(userEmail)
                .orElseThrow(()-> new UserNotFoundException("User not found"));
        Order order = orderRepository.findByUserIdAndStatus(user.getUserId(), OrderStatus.DRAFT)
                .orElseThrow(()-> new RuntimeException("No draft order found"));
        return orderMapper.toOrderResponse(order);
    }

    public OrderResponse checkout(String userEmail, CheckoutRequest request){
        User user = userRepository.findByUserEmail(userEmail)
                .orElseThrow(()-> new UserNotFoundException("User not found"));
        Order order = orderRepository.findByUserIdAndStatus(user.getUserId(), OrderStatus.DRAFT)
                .orElseThrow(()-> new RuntimeException("No active cart found"));
        if(order.getItems().isEmpty()){
            throw new ItemNotFoundException("Item is Empty");
        }
        order.setStatus(OrderStatus.PLACED);
        order.setDeliveryAddress(request.getDeliveryAddress());
        order.setUpdatedAt(LocalDateTime.now());

        return orderMapper.toOrderResponse(orderRepository.save(order));
    }

    public OrderResponse cancelOrders(String orderId){
        Order order = orderRepository.findById(orderId)
                .orElseThrow(()-> new OrderNotFoundException("Order Not Found!!"));

        if(order.getStatus() == OrderStatus.DELIVERED){
            throw new RuntimeException("Delivered Orders cannot be cancelled");
        }

        order.getItems().forEach(item->
                productService.restoreProductQuantity(item.getProductId(), item.getQuantity()));

        order.setStatus(OrderStatus.PLACED);
        order.setUpdatedAt(LocalDateTime.now());
        return orderMapper.toOrderResponse(orderRepository.save(order));
    }

    public List<OrderResponse> getUserOrders(String userEmail){
        User user = userRepository.findByUserEmail(userEmail)
                .orElseThrow(()-> new UserNotFoundException("User not found"));
        return orderRepository.findByUserId(user.getUserId())
                .stream()
                .map(orderMapper::toOrderResponse)
                .collect(Collectors.toList());
    }
    public OrderResponse getOrderById(String orderId){
        Order order = orderRepository.findById(orderId)
                .orElseThrow(()-> new OrderNotFoundException("Order Not Found!!"));
        return orderMapper.toOrderResponse(order);
    }
    public List<OrderResponse> getAllOrders(){
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toOrderResponse)
                .collect(Collectors.toList());
    }

    public OrderResponse updateOrderStatus(String orderId, OrderStatus orderStatus){
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order Not Found!!"));

        order.setStatus(orderStatus);
        order.setUpdatedAt(LocalDateTime.now());
        return orderMapper.toOrderResponse(orderRepository.save(order));
    }


}
