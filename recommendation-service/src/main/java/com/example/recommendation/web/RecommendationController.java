package com.example.recommendation.web;

import com.example.recommendation.clients.MovieRestClient;
import com.example.recommendation.clients.UserRestClient;
import com.example.recommendation.model.Movie;
import com.example.recommendation.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
public class RecommendationController {

    private final UserRestClient userRestClient;
    private final MovieRestClient movieRestClient;
    private final WebClient.Builder webClientBuilder;

    @GetMapping("/recommendations/{userId}")
    public List<Movie> getRecommendations(@PathVariable Long userId,
            @org.springframework.web.bind.annotation.RequestParam(required = false) String genre) {
        // 1. Get User preferences
        User user = userRestClient.findUserById(userId);

        if (user == null || user.getGenresFavoris() == null) {
            return List.of();
        }

        List<String> favorites = user.getGenresFavoris();

        // 2. Get Movies from Movie Service (Internal)
        List<Movie> internalMovies;
        if (genre != null && !genre.isEmpty()) {
            internalMovies = new ArrayList<>(movieRestClient.getMoviesByGenre(genre).getContent());
        } else {
            internalMovies = new ArrayList<>(movieRestClient.findAllMovies().getContent());
        }

        List<Movie> recommended = internalMovies; // No need to filter again if fetched by genre

        // 3. (Bonus) Enrich or fetch from External API using WebClient
        // ...

        return recommended;
    }
}
