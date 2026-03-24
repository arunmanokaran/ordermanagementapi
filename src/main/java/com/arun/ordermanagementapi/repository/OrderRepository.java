package com.arun.ordermanagementapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.arun.ordermanagementapi.entity.Order;


@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    @EntityGraph(attributePaths = "orderItems")
    @Query("""
        select distinct o
        from Order o
        join o.orderItems oi
        where oi.productName = :productName
        """)
    List<Order> findByProductName(String productName);
}
