package com.example.recommendation.model;

import lombok.Data;
import java.util.List;

@Data
public class User {
    private Long id;
    private String nom;
    private String email;
    private List<String> genresFavoris;
}
