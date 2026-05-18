package nextoo.academy.mymovies.service;

import nextoo.academy.mymovies.model.*;
import nextoo.academy.mymovies.service.external.MoviesApiService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MoviesService {
    MoviesApiService moviesApiService;

    public MoviesService(MoviesApiService moviesApiService) {
        this.moviesApiService = moviesApiService;
    }

    public List<Genre> getAllGenres() {
        return moviesApiService.getAllGenres();
    }

    public List<KeyWord> getKeyWordsByName(String query) {
        return moviesApiService.getKeyWordsMatching(query);
    }

    public List<Person> getPersonByName(String query, Boolean acceptAdults) {
        return moviesApiService.getPersonsMatching(query, acceptAdults != null && acceptAdults);
    }

    public Movie getMovieById(Long id) {
        return moviesApiService.getMovieById(id);
    }

    public List<ShortMovie> getMoviesByPreferences(Preferences preferences) { return moviesApiService.getMoviesWithPreference(preferences); }
}
