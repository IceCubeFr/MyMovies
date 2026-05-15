package nextoo.academy.mymovies.controller;

import jakarta.annotation.Nullable;
import nextoo.academy.mymovies.model.Genre;
import nextoo.academy.mymovies.model.KeyWord;
import nextoo.academy.mymovies.model.Person;
import nextoo.academy.mymovies.service.MoviesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
    public ResponseEntity<String> browseMovies() {
        return ResponseEntity.ok("Cet endpoint prendra en paramètre les critères de filtrage (correspondant au profil) et renverra une liste des 10 meilleurs films correspondants aux critères et une erreur 401 si l'utilisateur n'est pas connecté");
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
}
