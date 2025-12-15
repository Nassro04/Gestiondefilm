package com.example.recommendation.clients;

import com.example.recommendation.model.Movie;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "movie-service")
public interface MovieRestClient {
    // Calling the Spring Data REST endpoint if it exposes search
    // Assuming /movies/search/findAllByGenre?genre=... exists.
    // If not, standard findAll with client side filter, or better, add search
    // method in repo.
    // For now, I will assume a standard implementation or use /movies for
    // simplicity in example.

    @GetMapping("/movies")
    PagedModel<Movie> findAllMovies();

    @GetMapping("/movies/search/findByGenre")
    PagedModel<Movie> getMoviesByGenre(@RequestParam("genre") String genre);
}
