package com.example.recommendation.model;

import lombok.Data;

@Data
public class Movie {
    private Long id;
    private String titre;
    private String genre;
    private int annee;
    private String description;
    private String posterUrl;
}
