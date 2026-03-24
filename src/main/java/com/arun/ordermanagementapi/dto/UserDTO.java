package com.arun.ordermanagementapi.dto;

import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;

@Component
@Getter
@Setter
public class UserDTO {
    
    Long id;
    String name;
    String email;
    int age;
}
