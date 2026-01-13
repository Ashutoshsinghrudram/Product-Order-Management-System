package com.boot.managementsystem.service;

import com.boot.managementsystem.entity.Order;
import com.boot.managementsystem.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    // 1️⃣ Create Order
    @Transactional
    public Order saveOrder(Order order) {
        order.setOrderDate(LocalDateTime.now());
        order.setOrderStatus("PLACED");
        return orderRepository.save(order);
    }

    // 2️⃣ Get All Orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // 3️⃣ Get Order By ID
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    // 4️⃣ Update Order
    @Transactional
    public Order updateOrder(Long id, Order order) {
        Order existingOrder = getOrderById(id);

        existingOrder.setProductName(order.getProductName());
        existingOrder.setQuantity(order.getQuantity());
        existingOrder.setTotalPrice(order.getTotalPrice());
        existingOrder.setOrderStatus(order.getOrderStatus());

        return orderRepository.save(existingOrder);
    }

    // 5️⃣ Delete Order (service method, NO @DeleteMapping)
    @Transactional
    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }
}
