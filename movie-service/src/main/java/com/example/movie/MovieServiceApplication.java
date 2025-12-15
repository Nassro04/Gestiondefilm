package com.example.movie;

import com.example.movie.entities.Movie;
import com.example.movie.repositories.MovieRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class MovieServiceApplication {

        public static void main(String[] args) {
                SpringApplication.run(MovieServiceApplication.class, args);
        }

        @Bean
        CommandLineRunner start(MovieRepository movieRepository) {
                return args -> {
                        try {

                                movieRepository.deleteAll();

                                // Action (5)
                                movieRepository.save(new Movie(null, "The Dark Knight", "Action", 2008,
                                                "Batman vs Joker", "/posters/dark_knight.png"));
                                movieRepository.save(new Movie(null, "Avengers: Endgame", "Action", 2019,
                                                "Heroes assemble", "/posters/avengers.png"));
                                movieRepository.save(new Movie(null, "Gladiator", "Action", 2000,
                                                "Roman general revenge", "/posters/gladiator.jpg"));
                                movieRepository.save(new Movie(null, "Die Hard", "Action", 1988,
                                                "Skyscraper hostage crisis", "/posters/die_hard.jpg"));
                                movieRepository.save(new Movie(null, "Mad Max: Fury Road", "Action", 2015,
                                                "Post-apocalyptic chase", "/posters/mad_max_fury_road.jpg"));

                                // Sci-Fi (5)
                                movieRepository.save(new Movie(null, "Inception", "Sci-Fi", 2010,
                                                "Dream within a dream", "/posters/inception.png"));
                                movieRepository.save(new Movie(null, "Interstellar", "Sci-Fi", 2014, "Space travel",
                                                "/posters/interstellar.png"));
                                movieRepository.save(new Movie(null, "The Matrix", "Sci-Fi", 1999, "Simulation reality",
                                                "/posters/matrix.png"));
                                movieRepository.save(new Movie(null, "Alien", "Sci-Fi", 1979, "Space horror",
                                                "/posters/alien.png"));
                                movieRepository.save(new Movie(null, "Blade Runner 2049", "Sci-Fi", 2017,
                                                "Replicant detective", null));

                                // Drama (5)
                                movieRepository.save(new Movie(null, "Fight Club", "Drama", 1999,
                                                "Underground fight club", "/posters/fight_club.png"));
                                movieRepository.save(new Movie(null, "Forrest Gump", "Drama", 1994,
                                                "Life journey of Forrest", "/posters/forrest_gump.png"));
                                movieRepository.save(new Movie(null, "The Shawshank Redemption", "Drama", 1994,
                                                "Prison hope", "/posters/the_shawshank_redemption.jpg"));
                                movieRepository.save(new Movie(null, "Parasite", "Drama", 2019,
                                                "Class struggle thriller", "/posters/parasite.jpg"));
                                movieRepository.save(new Movie(null, "Oppenheimer", "Drama", 2023,
                                                "Atomic bomb biography", null));

                                // Comedy (5)
                                movieRepository.save(new Movie(null, "The Grand Budapest Hotel", "Comedy", 2014,
                                                "Hotel concierge adventures", "/posters/grand_budapest.png"));
                                movieRepository.save(new Movie(null, "The Truman Show", "Comedy", 1998,
                                                "Reality TV life", "/posters/truman_show.png"));
                                movieRepository.save(
                                                new Movie(null, "Superbad", "Comedy", 2007, "High school party", null));
                                movieRepository.save(
                                                new Movie(null, "The Mask", "Comedy", 1994, "Green faced hero", null));
                                movieRepository.save(new Movie(null, "The Hangover", "Comedy", 2009,
                                                "Vegas bachelor party", null));

                                // Horror (5)
                                movieRepository.save(new Movie(null, "The Shining", "Horror", 1980,
                                                "Haunted hotel madness", "/posters/shining.png"));
                                movieRepository.save(new Movie(null, "Psycho", "Horror", 1960, "Motel killer",
                                                "/posters/psycho.jpg"));
                                movieRepository.save(
                                                new Movie(null, "Get Out", "Horror", 2017, "Suburban nightmare", null));
                                movieRepository.save(new Movie(null, "The Exorcist", "Horror", 1973,
                                                "Possession terror", "/posters/the_exorcist.jpg"));
                                movieRepository.save(new Movie(null, "It", "Horror", 2017, "Clown monster", null));

                                // Romance (5)
                                movieRepository.save(new Movie(null, "Titanic", "Romance", 1997, "Shipwreck romance",
                                                "/posters/titanic.png"));
                                movieRepository.save(new Movie(null, "La La Land", "Romance", 2016,
                                                "Musical love story", "/posters/lala_land.png"));
                                movieRepository.save(new Movie(null, "The Notebook", "Romance", 2004, "Enduring love",
                                                null));
                                movieRepository.save(
                                                new Movie(null, "Casablanca", "Romance", 1942, "Wartime love",
                                                                "/posters/casablanca.jpg"));
                                movieRepository.save(new Movie(null, "Pride & Prejudice", "Romance", 2005,
                                                "Period romance", null));

                                // Fantasy (5)
                                movieRepository.save(new Movie(null, "The Lord of the Rings: The Return of the King",
                                                "Fantasy", 2003, "Epic fantasy adventure", "/posters/lotr.png"));
                                movieRepository.save(new Movie(null, "Harry Potter and the Sorcerer's Stone", "Fantasy",
                                                2001, "Wizard school", "/posters/harry_potter.png"));
                                movieRepository.save(
                                                new Movie(null, "Avatar", "Fantasy", 2009, "Blue alien world", null));
                                movieRepository.save(new Movie(null, "Pan's Labyrinth", "Fantasy", 2006,
                                                "Dark fairy tale", "/posters/pans_labyrinth.jpg"));
                                movieRepository.save(new Movie(null, "The Wizard of Oz", "Fantasy", 1939,
                                                "Over the rainbow", "/posters/the_wizard_of_oz.jpg"));

                                // Animation (5)
                                movieRepository.save(new Movie(null, "Spirited Away", "Animation", 2001,
                                                "Spirit world adventure", "/posters/spirited_away.png"));
                                movieRepository.save(new Movie(null, "The Lion King", "Animation", 1994,
                                                "Simba's journey", "/posters/lion_king.png"));
                                movieRepository.save(new Movie(null, "Toy Story", "Animation", 1995, "Toys come alive",
                                                "/posters/toy_story.jpg"));
                                movieRepository.save(new Movie(null, "Spider-Man: Into the Spider-Verse", "Animation",
                                                2018, "Multiverse spiders",
                                                "/posters/spiderman_into_the_spiderverse.jpg"));
                                movieRepository.save(new Movie(null, "Inside Out", "Animation", 2015,
                                                "Emotions in head", "/posters/inside_out.jpg"));

                                // Crime (5)
                                movieRepository.save(new Movie(null, "The Godfather", "Crime", 1972, "Mafia family",
                                                "/posters/godfather.png"));
                                movieRepository.save(new Movie(null, "Pulp Fiction", "Crime", 1994, "Tarantino classic",
                                                "/posters/pulp_fiction.png"));
                                movieRepository.save(new Movie(null, "Goodfellas", "Crime", 1990, "Mob life",
                                                "/posters/goodfellas.jpg"));
                                movieRepository.save(
                                                new Movie(null, "Se7en", "Crime", 1995, "Serial killer hunt",
                                                                "/posters/se7en.jpg"));
                                movieRepository.save(new Movie(null, "The Silence of the Lambs", "Crime", 1991,
                                                "Cannibal interview", "/posters/the_silence_of_the_lambs.jpg"));

                                // History (5)
                                movieRepository.save(new Movie(null, "Schindler's List", "History", 1993,
                                                "Holocaust drama", "/posters/schindlers_list.png"));
                                movieRepository.save(new Movie(null, "1917", "History", 2019, "WWI mission",
                                                "/posters/1917.png"));
                                movieRepository.save(new Movie(null, "Braveheart", "History", 1995, "Scottish freedom",
                                                "/posters/braveheart.jpg"));
                                movieRepository.save(new Movie(null, "Saving Private Ryan", "History", 1998,
                                                "WWII rescue", "/posters/saving_private_ryan.jpg"));
                                movieRepository.save(new Movie(null, "Apollo 13", "History", 1995,
                                                "Space mission survival", null));

                                System.out.println("MOVIES LOADED SUCCESSFULLY");
                        } catch (Exception e) {
                                e.printStackTrace();
                                System.err.println("FAILED TO LOAD MOVIES: " + e.getMessage());
                        }
                };
        }
}
