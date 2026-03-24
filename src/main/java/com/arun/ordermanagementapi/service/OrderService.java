package com.arun.ordermanagementapi.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.arun.ordermanagementapi.entity.Order;
import com.arun.ordermanagementapi.entity.OrderItem;
import com.arun.ordermanagementapi.exception.NoOrderFoundExecption;
import com.arun.ordermanagementapi.repository.OrderRepository;
import com.arun.ordermanagementapi.repository.UserRepository;

@Service
@Transactional
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    public Order createOrder(Order order) {
        if (order.getUserId() == null) {
            throw new IllegalArgumentException("userId is required");
        }
        if (!userRepository.existsById(order.getUserId())) {
            throw new RuntimeException("No user found with id " + order.getUserId());
        }

        List<OrderItem> orderItems = order.getOrderItems();
        if (orderItems != null) {
            for (OrderItem orderItem : orderItems) {
                orderItem.setOrder(order);
            }
        }

        return orderRepository.save(order);
    }

    public Order getOrderById(Long id) {

        Order order = orderRepository.findById(id).orElseThrow(() -> new NoOrderFoundExecption("No order found with id " + id));

        return order;
    }

    public List<Order> getOrderWithItem(String productName) {

        try {
            
            return orderRepository.findByProductName(productName);

        } catch(RuntimeException e)
        {
            throw new RuntimeException("No order found for the product ");
        }
    }

    public Page<Order> getOrderByPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        
        return orderRepository.findAll(pageable);
    }

}
