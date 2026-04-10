package com.mimitech.ecommerce.controller;

import com.mimitech.ecommerce.model.Order;
import com.mimitech.ecommerce.model.OrderStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    
    private List<Order> orders = new ArrayList<>();
    private long nextOrderId = 1;
    private long nextOrderItemId = 1;
    
    public OrderController() {
        // 初始化一些测试订单
        Order order1 = new Order();
        order1.setId(nextOrderId++);
        order1.setCustomerId("CUST001");
        order1.setCustomerName("张三");
        order1.setTotalAmount(new BigDecimal("2999.98"));
        order1.setStatus(OrderStatus.PENDING);
        order1.setCreatedAt(LocalDateTime.now());
        orders.add(order1);
        
        Order order2 = new Order();
        order2.setId(nextOrderId++);
        order2.setCustomerId("CUST002");
        order2.setCustomerName("李四");
        order2.setTotalAmount(new BigDecimal("1599.99"));
        order2.setStatus(OrderStatus.PROCESSING);
        order2.setCreatedAt(LocalDateTime.now().minusHours(2));
        orders.add(order2);
    }
    
    @GetMapping
    public List<Order> getAllOrders() {
        return orders;
    }
    
    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orders.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("订单不存在，ID: " + id));
    }
    
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        order.setId(nextOrderId++);
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
        orders.add(order);
        return order;
    }
    
    @PutMapping("/{id}/status")
    public Order updateOrderStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        order.setUpdatedAt(LocalDateTime.now());
        return order;
    }
    
    @DeleteMapping("/{id}")
    public void cancelOrder(@PathVariable Long id) {
        Order order = getOrderById(id);
        order.setStatus(OrderStatus.CANCELLED);
        order.setUpdatedAt(LocalDateTime.now());
    }
    
    @GetMapping("/customer/{customerId}")
    public List<Order> getOrdersByCustomer(@PathVariable String customerId) {
        return orders.stream()
                .filter(o -> o.getCustomerId().equals(customerId))
                .toList();
    }
    
    @GetMapping("/status/{status}")
    public List<Order> getOrdersByStatus(@PathVariable OrderStatus status) {
        return orders.stream()
                .filter(o -> o.getStatus() == status)
                .toList();
    }
    
    @GetMapping("/search")
    public List<Order> searchOrders(
            @RequestParam(required = false) String customerName,
            @RequestParam(required = false) LocalDateTime startDate,
            @RequestParam(required = false) LocalDateTime endDate,
            @RequestParam(required = false) BigDecimal minAmount,
            @RequestParam(required = false) BigDecimal maxAmount) {
        
        return orders.stream()
                .filter(o -> customerName == null || o.getCustomerName().contains(customerName))
                .filter(o -> startDate == null || o.getCreatedAt().isAfter(startDate))
                .filter(o -> endDate == null || o.getCreatedAt().isBefore(endDate))
                .filter(o -> minAmount == null || o.getTotalAmount().compareTo(minAmount) >= 0)
                .filter(o -> maxAmount == null || o.getTotalAmount().compareTo(maxAmount) <= 0)
                .toList();
    }
}
