package com.arun.ordermanagementapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arun.ordermanagementapi.entity.Order;
import com.arun.ordermanagementapi.service.OrderService;




@RestController
@RequestMapping("/orders")
public class OrderController {
    
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(@RequestBody Order order) {
        try {
            
            return ResponseEntity.ok(orderService.createOrder(order));
        } catch( RuntimeException e) {
            return ResponseEntity.status(404).body("An error occured " + e);
        }
    }

    @GetMapping("/getOrder/{id}")
    public ResponseEntity<?> getMethodName(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(orderService.getOrderById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Unable to find Order " + e);
        }
    }

    @GetMapping("/getOrderWithItem/{productName}")
    public ResponseEntity<?> getOrderWithItem(@PathVariable String productName) {
        try {
            return ResponseEntity.ok(orderService.getOrderWithItem(productName));
        } catch(RuntimeException e) {
            return ResponseEntity.status(404).body("Unable to find any order with item: " + productName);
        }
    }
    
}
