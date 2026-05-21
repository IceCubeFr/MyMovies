package nextoo.academy.mymovies.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Gestion des films", description = "Récupération des données liées aux films")
public class MoviesController {
    final MoviesService moviesService;

    public MoviesController(MoviesService moviesService) {
        this.moviesService = moviesService;
    }

    @GetMapping
    @Operation(summary = "Récupération des 10 films les plus populaires filtrés par préférences")
    @ApiResponse(responseCode = "200", description = "Les données ont été correctement récupérées")
    @ApiResponse(responseCode = "503", description = "La récupération des données de l'API a échoué")
    @ApiResponse(responseCode = "401", description = "Uniquement si authentification fournie : L'authentification a échoué")
    public ResponseEntity<List<ShortMovie>> browseMovies(Preferences preferences) {
        return ResponseEntity.of(Optional.of(moviesService.getMoviesByPreferences(preferences)));
    }

    @GetMapping("/topyear/{year}")
    @Operation(summary = "Récupération des 10 films les mieux notés de l'année donnée")
    @ApiResponse(responseCode = "200", description = "Les données ont été correctement récupérées")
    @ApiResponse(responseCode = "503", description = "La récupération des données de l'API a échoué")
    public ResponseEntity<List<ShortMovie>> topYearMovies(@PathVariable Integer year) {
        return ResponseEntity.of(Optional.of(moviesService.getBestMoviesByYear(year)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupération des détails du film par ID")
    @ApiResponse(responseCode = "200", description = "Les données ont été correctement récupérées")
    @ApiResponse(responseCode = "404", description = "La resource demandée n'existe pas")
    @ApiResponse(responseCode = "503", description = "La récupération des données de l'API a échoué")
    public ResponseEntity<Movie> getMovie(@PathVariable long id) {
        return ResponseEntity.of(Optional.of(moviesService.getMovieById(id)));
    }

    @GetMapping("/person/search")
    @Operation(summary = "Recherche des 20 personnes dont le nom correspond le plus à la recherche")
    @ApiResponse(responseCode = "200", description = "Les données ont été correctement récupérées")
    @ApiResponse(responseCode = "503", description = "La récupération des données de l'API a échoué")
    public ResponseEntity<List<Person>> searchPerson(@RequestParam String q, @RequestParam @Nullable Boolean acceptAdults) {
        return ResponseEntity.of(Optional.of(moviesService.getPersonByName(q, acceptAdults)));
    }

    @GetMapping("/keyword/search")
    @Operation(summary = "Recherche des 20 mots clés dont le nom correspond le plus à la recherche")
    @ApiResponse(responseCode = "200", description = "Les données ont été correctement récupérées")
    @ApiResponse(responseCode = "503", description = "La récupération des données de l'API a échoué")
    public ResponseEntity<List<KeyWord>> searchKeyword(@RequestParam String q) {
        return ResponseEntity.of(Optional.of(moviesService.getKeyWordsByName(q)));
    }

    @GetMapping("/genres")
    @Operation(summary = "Récupération de la liste des genres disponibles sur l'API")
    @ApiResponse(responseCode = "200", description = "Les données ont été correctement récupérées")
    @ApiResponse(responseCode = "503", description = "La récupération des données de l'API a échoué")
    public ResponseEntity<List<Genre>> searchGenres() {
        return ResponseEntity.of(Optional.of(moviesService.getAllGenres()));
    }

    @PostMapping("/watched")
    @Operation(summary = "Marquer un film comme lu")
    @ApiResponse(responseCode = "200", description = "Le film a été marqué comme lu")
    @ApiResponse(responseCode = "409", description = "Le film a déjà été marqué comme lu")
    public ResponseEntity<String> markMovieAsWatched(@RequestBody MovieInDTO movieInDTO) {
        moviesService.markMovieAsWatched(movieInDTO.movieId());
        return ResponseEntity.status(HttpStatus.CREATED).body("Created!");
    }
}
