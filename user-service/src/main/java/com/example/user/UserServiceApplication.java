package com.example.user;

import com.example.user.entities.User;
import com.example.user.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;

@SpringBootApplication
@EnableDiscoveryClient
public class UserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(UserRepository userRepository) {
        return args -> {
            userRepository.deleteAll(); // Clean up old users (Alice, Bob, etc.)

            userRepository
                    .save(new User(null, "Anas", "anas@test.com", Arrays.asList("Sci-Fi", "Action", "Adventure")));
            userRepository
                    .save(new User(null, "Ilias", "ilias@test.com", Arrays.asList("Drama", "History", "Fantasy")));
        };
    }
}
