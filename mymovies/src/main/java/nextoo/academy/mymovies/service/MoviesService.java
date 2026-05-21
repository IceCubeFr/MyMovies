package nextoo.academy.mymovies.service;

import nextoo.academy.mymovies.data.entities.WatchedMoviesEntity;
import nextoo.academy.mymovies.data.repositories.AccountRepository;
import nextoo.academy.mymovies.data.repositories.WatchedMoviesRepository;
import nextoo.academy.mymovies.exceptions.MovieAlreadyMarkedAsWatchedException;
import nextoo.academy.mymovies.exceptions.UserNotAuthenticatedException;
import nextoo.academy.mymovies.model.*;
import nextoo.academy.mymovies.service.external.MoviesApiService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MoviesService {
    MoviesApiService moviesApiService;
    WatchedMoviesRepository watchedMoviesRepository;
    AccountRepository accountRepository;

    public MoviesService(MoviesApiService moviesApiService, WatchedMoviesRepository watchedMoviesRepository, AccountRepository accountRepository) {
        this.moviesApiService = moviesApiService;
        this.watchedMoviesRepository = watchedMoviesRepository;
        this.accountRepository = accountRepository;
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

    public List<ShortMovie> getMoviesByPreferences(Preferences preferences) {
        Account account;
        Preferences filter = preferences;
        try {
            account = AccountService.getAccount();
            filter = account.getPreferences() == null ?  preferences : account.getPreferences();
        } catch (UserNotAuthenticatedException _) {
            account = new Account();
        }
        List<Long> watched = watchedMoviesRepository
                .getWatchedMoviesByAccountId(account.getId()).stream()
                .mapToLong(WatchedMoviesEntity::getMovieId)
                .boxed().toList();
        List<ShortMovie> validMovies = new ArrayList<>();
        int page = 1;
        List<ShortMovie> search = moviesApiService.getMoviesWithPreference(filter, 1);
        while(validMovies.size() < 10 && !search.isEmpty()) {
            validMovies.addAll(search.stream()
                    .filter(movie -> !watched.contains(movie.id()))
                    .toList());
            search = moviesApiService.getMoviesWithPreference(filter, ++page);
        }
        return validMovies.subList(0, Math.min(validMovies.size(), 10));
    }

    public void markMovieAsWatched(Long movieId) {
        Account account = AccountService.getAccount();
        List<Long> watched = watchedMoviesRepository
                .getWatchedMoviesByAccountId(AccountService.getAccount().getId()).stream()
                .mapToLong(WatchedMoviesEntity::getMovieId)
                .boxed().toList();
        if(watched.contains(movieId)) {
            throw new MovieAlreadyMarkedAsWatchedException("This movie is already marked as watched");
        }
        WatchedMoviesEntity entity = new  WatchedMoviesEntity();
        entity.setMovieId(movieId);
        entity.setAccount(accountRepository.findById(account.getId()).orElse(null));
        watchedMoviesRepository.save(entity);
    }

    public List<ShortMovie> getBestMoviesByYear(Integer year) {
        return moviesApiService.getBestMoviesByYear(year);
    }
}
