package nextoo.academy.mymovies.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/browse")
public class MoviesController {
    @GetMapping
    public ResponseEntity<String> browseMovies() {
        return ResponseEntity.ok("Cet endpoint prendra en paramètre les critères de filtrage (correspondant au profil) et renverra une liste des 10 meilleurs films correspondants aux critères et une erreur 401 si l'utilisateur n'est pas connecté");
    }

    @GetMapping("/person/search")
    public ResponseEntity<String> searchPerson(@RequestParam String q) {
        return ResponseEntity.ok("Cet endpoint prendra en paramètre un nom et reverra une liste de personnes ayant un nom correspondant aux critères et une erreur 401 si la personne n'est pas authentifiée");
    }

    @GetMapping("/keyword/search")
    public ResponseEntity<String> searchKeyword(@RequestParam String q) {
        return ResponseEntity.ok("Cet endpoint prendra en paramètre un nom et reverra une liste de keywords ayant un nom correspondant aux critères et une erreur 401 si la personne n'est pas authentifiée");
    }

    @GetMapping("/genres")
    public ResponseEntity<String> searchGenres() {
        return ResponseEntity.ok("Cet endpoint ne prendra pas de paramètres et reverra la liste des genres de films qui existent et une erreur 401 si la personne n'est pas authentifiée");
    }
}
