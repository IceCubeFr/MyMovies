package nextoo.academy.mymovies.service;

import nextoo.academy.mymovies.model.Genre;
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
}
