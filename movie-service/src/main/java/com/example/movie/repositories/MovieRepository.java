package com.example.movie.repositories;

import com.example.movie.entities.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import java.util.Collection;

@RepositoryRestResource
public interface MovieRepository extends JpaRepository<Movie, Long> {
    // Expose findByGenre for search
    // http://localhost:8081/movies/search/findByGenre?genre=Action
    Collection<Movie> findByGenre(@Param("genre") String genre);
}
