package com.arun.ordermanagementapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.arun.ordermanagementapi.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    public User findByEmail(String email);

    public List<User> findByAgeGreaterThan(int age);
}
