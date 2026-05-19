package nextoo.academy.mymovies.controller;

import jakarta.annotation.Nullable;
import nextoo.academy.mymovies.controller.dto.in.MovieInDTO;
import nextoo.academy.mymovies.model.*;
import nextoo.academy.mymovies.service.MoviesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/browse")
public class MoviesController {
    MoviesService moviesService;

    public MoviesController(MoviesService moviesService) {
        this.moviesService = moviesService;
    }

    @GetMapping
    public ResponseEntity<List<ShortMovie>> browseMovies(Preferences preferences) {
        return ResponseEntity.of(Optional.of(moviesService.getMoviesByPreferences(preferences)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovie(@PathVariable long id) {
        return ResponseEntity.of(Optional.of(moviesService.getMovieById(id)));
    }

    @GetMapping("/person/search")
    public ResponseEntity<List<Person>> searchPerson(@RequestParam String q, @RequestParam @Nullable Boolean acceptAdults) {
        return ResponseEntity.of(Optional.of(moviesService.getPersonByName(q, acceptAdults)));
    }

    @GetMapping("/keyword/search")
    public ResponseEntity<List<KeyWord>> searchKeyword(@RequestParam String q) {
        return ResponseEntity.of(Optional.of(moviesService.getKeyWordsByName(q)));
    }

    @GetMapping("/genres")
    public ResponseEntity<List<Genre>> searchGenres() {
        return ResponseEntity.of(Optional.of(moviesService.getAllGenres()));
    }

    @PostMapping("/watched")
    public ResponseEntity<String> markMovieAsWatched(@RequestBody MovieInDTO movieInDTO) {
        moviesService.markMovieAsWatched(movieInDTO.movieId());
        return ResponseEntity.status(HttpStatus.CREATED).body("Created!");
    }
}
