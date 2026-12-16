package com.example.loan_application.client;

import com.example.loan_application.dto.UserResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class UserClient{
    private final RestTemplate restTemplate;
    public UserClient(){
        this.restTemplate=new RestTemplate();
    }
    public UserResponse getUserById(Long id) {
        String url = "http://localhost:8081/api/users/" + id;
        return restTemplate.getForObject(url, UserResponse.class);
    }
}