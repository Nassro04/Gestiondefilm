package com.example.recommendation.clients;

import com.example.recommendation.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service")
public interface UserRestClient {
    @GetMapping("/users/{id}")
    User findUserById(@PathVariable("id") Long id);
}
