package com.mimitech.ecommerce.service;

import com.mimitech.ecommerce.model.Order;
import com.mimitech.ecommerce.model.OrderItem;
import com.mimitech.ecommerce.model.OrderStatus;
import com.mimitech.ecommerce.model.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    
    private List<Order> orders = new ArrayList<>();
    private List<Product> products = new ArrayList<>();
    private long nextOrderId = 1;
    
    public OrderService() {
        // 初始化一些测试产品
        Product p1 = new Product();
        p1.setId(1L);
        p1.setName("笔记本电脑");
        p1.setPrice(new BigDecimal("5999.99"));
        p1.setStock(50);
        products.add(p1);
        
        Product p2 = new Product();
        p2.setId(2L);
        p2.setName("智能手机");
        p2.setPrice(new BigDecimal("3999.99"));
        p2.setStock(100);
        products.add(p2);
        
        // 初始化一些测试订单
        Order order1 = createSampleOrder("CUST001", "张三");
        orders.add(order1);
        
        Order order2 = createSampleOrder("CUST002", "李四");
        orders.add(order2);
    }
    
    private Order createSampleOrder(String customerId, String customerName) {
        Order order = new Order();
        order.setId(nextOrderId++);
        order.setCustomerId(customerId);
        order.setCustomerName(customerName);
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
        
        // 添加订单项
        List<OrderItem> items = new ArrayList<>();
        
        OrderItem item1 = new OrderItem();
        item1.setId(1L);
        item1.setProductId(1L);
        item1.setProductName("笔记本电脑");
        item1.setQuantity(1);
        item1.setUnitPrice(new BigDecimal("5999.99"));
        item1.setTotalPrice(new BigDecimal("5999.99"));
        items.add(item1);
        
        OrderItem item2 = new OrderItem();
        item2.setId(2L);
        item2.setProductId(2L);
        item2.setProductName("智能手机");
        item2.setQuantity(1);
        item2.setUnitPrice(new BigDecimal("3999.99"));
        item2.setTotalPrice(new BigDecimal("3999.99"));
        items.add(item2);
        
        order.setItems(items);
        
        // 计算总金额
        BigDecimal total = items.stream()
                .map(OrderItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalAmount(total);
        
        return order;
    }
    
    public List<Order> getAllOrders() {
        return orders;
    }
    
    public Order getOrderById(Long id) {
        return orders.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("订单不存在，ID: " + id));
    }
    
    public Order createOrder(Order order) {
        // 验证库存
        for (OrderItem item : order.getItems()) {
            Product product = getProductById(item.getProductId());
            if (product.getStock() < item.getQuantity()) {
                throw new RuntimeException("产品库存不足: " + product.getName());
            }
        }
        
        // 扣减库存
        for (OrderItem item : order.getItems()) {
            Product product = getProductById(item.getProductId());
            product.setStock(product.getStock() - item.getQuantity());
        }
        
        // 设置订单信息
        order.setId(nextOrderId++);
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
        
        // 计算总金额
        BigDecimal total = order.getItems().stream()
                .map(OrderItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalAmount(total);
        
        orders.add(order);
        return order;
    }
    
    public Order updateOrderStatus(Long id, OrderStatus status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        order.setUpdatedAt(LocalDateTime.now());
        return order;
    }
    
    public void cancelOrder(Long id) {
        Order order = getOrderById(id);
        
        // 如果订单未完成，恢复库存
        if (order.getStatus() != OrderStatus.COMPLETED && order.getStatus() != OrderStatus.CANCELLED) {
            for (OrderItem item : order.getItems()) {
                Product product = getProductById(item.getProductId());
                product.setStock(product.getStock() + item.getQuantity());
            }
        }
        
        order.setStatus(OrderStatus.CANCELLED);
        order.setUpdatedAt(LocalDateTime.now());
    }
    
    public List<Order> getOrdersByCustomer(String customerId) {
        return orders.stream()
                .filter(o -> o.getCustomerId().equals(customerId))
                .toList();
    }
    
    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orders.stream()
                .filter(o -> o.getStatus() == status)
                .toList();
    }
    
    public BigDecimal calculateRevenue(LocalDateTime startDate, LocalDateTime endDate) {
        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.COMPLETED)
                .filter(o -> startDate == null || o.getCreatedAt().isAfter(startDate))
                .filter(o -> endDate == null || o.getCreatedAt().isBefore(endDate))
                .map(Order::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    private Product getProductById(Long productId) {
        return products.stream()
                .filter(p -> p.getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("产品不存在，ID: " + productId));
    }
}
