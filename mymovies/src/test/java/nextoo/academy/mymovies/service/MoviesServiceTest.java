package nextoo.academy.mymovies.service;

import nextoo.academy.mymovies.data.entities.AccountEntity;
import nextoo.academy.mymovies.data.entities.WatchedMoviesEntity;
import nextoo.academy.mymovies.data.repositories.AccountRepository;
import nextoo.academy.mymovies.data.repositories.WatchedMoviesRepository;
import nextoo.academy.mymovies.exceptions.MovieAlreadyMarkedAsWatchedException;
import nextoo.academy.mymovies.model.*;
import nextoo.academy.mymovies.service.external.MoviesApiService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class MoviesServiceTest {
    @Mock
    private MoviesApiService moviesApiService;

    @Mock
    private WatchedMoviesRepository watchedMoviesRepository;

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private MoviesService moviesService;

    @Test
    void shouldReturnAllGenre() {
        // GIVEN
        Mockito.when(moviesApiService.getAllGenres())
                .thenReturn(List.of(new Genre(1, "genre")));

        // WHEN
        List<Genre> genres = moviesService.getAllGenres();

        // THEN
        List<Genre> expected = List.of(new Genre(1, "genre"));
        assertEquals(expected, genres);
    }

    @Test
    void shouldReturnKeyWordsByName() {
        // GIVEN
        Mockito.when(moviesApiService.getKeyWordsMatching(Mockito.anyString()))
                .thenReturn(List.of(new KeyWord(1, "action-packed")));

        // WHEN
        List<KeyWord> result = moviesService.getKeyWordsByName("action-packed");

        // THEN
        List<KeyWord> expected = List.of(new KeyWord(1, "action-packed"));
        assertEquals(expected, result);
    }

    @Test
    void shouldReturnPersonByNameWhenAcceptAdultsIsTrue() {
        // GIVEN
        Mockito.when(moviesApiService.getPersonsMatching("Tom Cruise", true))
                .thenReturn(List.of(new Person(10,
                        "Tom Cruise",
                        "Thomas Mapother",
                        "Acting",
                        false,
                        90.0,
                        "/path.jpg",
                        List.of())));

        // WHEN
        List<Person> result = moviesService.getPersonByName("Tom Cruise", true);

        // THEN
        List<Person> expected = List.of(new Person(
                10,
                "Tom Cruise",
                "Thomas Mapother",
                "Acting",
                false,
                90.0,
                "/path.jpg",
                List.of()));
        assertEquals(expected, result);
    }

    @Test
    void shouldReturnPersonByNameWhenAcceptAdultsIsFalse() {
        // GIVEN
        Mockito.when(moviesApiService.getPersonsMatching("Tom Cruise", false))
                .thenReturn(List.of(new Person(10,
                        "Tom Cruise",
                        "Thomas Mapother",
                        "Acting",
                        false,
                        90.0,
                        "/path.jpg",
                        List.of())));

        // WHEN
        List<Person> result = moviesService.getPersonByName("Tom Cruise", false);

        // THEN
        List<Person> expected = List.of(new Person(
                10,
                "Tom Cruise",
                "Thomas Mapother",
                "Acting",
                false,
                90.0,
                "/path.jpg",
                List.of()));
        assertEquals(expected, result);
    }

    @Test
    void shouldReturnPersonByNameWhenAcceptAdultsIsNull() {
        // GIVEN
        Mockito.when(moviesApiService.getPersonsMatching("Tom Cruise", false))
                .thenReturn(List.of(new Person(10,
                        "Tom Cruise",
                        "Thomas Mapother",
                        "Acting",
                        false,
                        90.0,
                        "/path.jpg",
                        List.of())));

        // WHEN
        List<Person> result = moviesService
                .getPersonByName("Tom Cruise", null);

        // THEN
        List<Person> expected = List.of(new Person(10,
                "Tom Cruise",
                "Thomas Mapother",
                "Acting",
                false,
                90.0,
                "/path.jpg",
                List.of()));
        assertEquals(expected, result);
    }

    @Test
    void shouldReturnMovieById() {
        // GIVEN
        Long movieId = 42L;
        Movie mockMovie = new Movie(
                movieId,
                "Inception",
                "Tagline",
                "Overview",
                "/poster.jpg",
                "/backdrop.jpg",
                null,
                150000000L, 800000000L,
                List.of(),
                "https://homepage.com",
                "en",
                95.0,
                List.of(),
                LocalDate.of(2000, 1, 1),
                List.of(),
                List.of(),
                false
        );
        Mockito.when(moviesApiService.getMovieById(movieId)).thenReturn(mockMovie);

        // WHEN
        Movie result = moviesService.getMovieById(movieId);

        // THEN
        assertEquals(mockMovie, result);
    }

    @Test
    void shouldReturnMoviesByPreferences() {
        // GIVEN
        Preferences preferences = new Preferences(1L, 10L, List.of(), List.of(), false);
        List<ShortMovie> mockShortMovies = List.of(
                new ShortMovie(1L,
                        "Inception",
                        "Overview",
                        "/poster.jpg",
                        "/backdrop.jpg",
                        List.of(1L),
                        "en",
                        95.0,
                        LocalDate.of(2000, 1, 1),
                        false)
        );
        Mockito.when(moviesApiService.getMoviesWithPreference(preferences, 1))
                .thenReturn(mockShortMovies);

        Mockito.when(moviesApiService.getMoviesWithPreference(preferences, 2))
                .thenReturn(List.of());

        Mockito.when(watchedMoviesRepository.getWatchedMoviesByAccountId(Mockito.anyLong()))
                .thenReturn(List.of());

        try (MockedStatic<AccountService> accountServiceMock =
                     Mockito.mockStatic(AccountService.class)) {
            accountServiceMock.when(AccountService::getAccount)
                    .thenReturn(new Account(1L, ""," ", null, List.of()));
            // WHEN
            List<ShortMovie> result = moviesService.getMoviesByPreferences(preferences);

            // THEN
            List<ShortMovie> expected = List.of(
                    new ShortMovie(1L,
                            "Inception",
                            "Overview",
                            "/poster.jpg",
                            "/backdrop.jpg",
                            List.of(1L),
                            "en",
                            95.0,
                            LocalDate.of(2000, 1, 1),
                            false)
            );
            assertEquals(expected, result);
        }
    }

    @Test
    void shouldReturnMoviesByPreferencesWithoutWatched() {
        // GIVEN
        Preferences preferences = new Preferences(1L, 10L, List.of(), List.of(), false);
        List<ShortMovie> mockShortMovies = List.of(
                new ShortMovie(1L,
                        "Inception",
                        "Overview",
                        "/poster.jpg",
                        "/backdrop.jpg",
                        List.of(1L),
                        "en",
                        95.0,
                        LocalDate.of(2000, 1, 1),
                        false)
        );
        Mockito.when(moviesApiService.getMoviesWithPreference(preferences, 1))
                .thenReturn(mockShortMovies);

        Mockito.when(moviesApiService.getMoviesWithPreference(preferences, 2))
                .thenReturn(List.of());

        Mockito.when(watchedMoviesRepository.getWatchedMoviesByAccountId(Mockito.anyLong()))
                .thenReturn(List.of(new WatchedMoviesEntity(new AccountEntity(), 1L)));

        try (MockedStatic<AccountService> accountServiceMock = Mockito.mockStatic(AccountService.class)) {
            accountServiceMock.when(AccountService::getAccount)
                    .thenReturn(new Account(1L, ""," ", null, List.of()));

            // WHEN
            List<ShortMovie> result = moviesService.getMoviesByPreferences(preferences);

            // THEN
            List<ShortMovie> expected = List.of();
            assertEquals(expected, result);
        }
    }

    @Test
    void shouldReturnMoviesByPreferencesWithTenMovies() {
        // GIVEN
        Preferences preferences = new Preferences(1L, 10L, List.of(), List.of(), false);
        ShortMovie movie = new ShortMovie(1L,
                "Inception",
                "Overview",
                "/poster.jpg",
                "/backdrop.jpg",
                List.of(1L),
                "en",
                95.0,
                LocalDate.of(2000, 1, 1),
                false);
        List<ShortMovie> mockShortMovies =
                List.of(movie, movie, movie, movie, movie, movie, movie, movie, movie, movie);
        Mockito.when(moviesApiService.getMoviesWithPreference(preferences, 1))
                .thenReturn(mockShortMovies);

        Mockito.when(moviesApiService.getMoviesWithPreference(preferences, 2))
                .thenReturn(List.of());

        Mockito.when(watchedMoviesRepository.getWatchedMoviesByAccountId(Mockito.anyLong()))
                .thenReturn(List.of());

        try (MockedStatic<AccountService> accountServiceMock = Mockito.mockStatic(AccountService.class)) {
            accountServiceMock.when(AccountService::getAccount)
                    .thenReturn(new Account(1L, "", " ", null, List.of()));

            // WHEN
            List<ShortMovie> result = moviesService.getMoviesByPreferences(preferences);

            // THEN
            List<ShortMovie> expected =
                    List.of(movie, movie, movie, movie, movie, movie, movie, movie, movie, movie);
            assertEquals(expected, result);
        }
    }

    @Test
    void shouldMarkMovieAsWatched() {
        // GIVEN
        Mockito.when(watchedMoviesRepository.getWatchedMoviesByAccountId(Mockito.anyLong()))
                .thenReturn(List.of());
        Mockito.when(accountRepository.findById(Mockito.anyLong()))
                .thenReturn(Optional.of(new AccountEntity()));

        try (MockedStatic<AccountService> accountServiceMock =
                     Mockito.mockStatic(AccountService.class)) {
            accountServiceMock.when(AccountService::getAccount)
                    .thenReturn(new Account(1L, "", " ", null, List.of()));

            // WHEN
            moviesService.markMovieAsWatched(1L);

            // THEN
            Mockito.verify(watchedMoviesRepository).save(any());
        }
    }

    @Test
    void shouldNotMarkMovieAsWatchedIfAlreadyWatched() {
        // GIVEN
        Mockito.when(watchedMoviesRepository.getWatchedMoviesByAccountId(Mockito.anyLong()))
                .thenReturn(List.of(new  WatchedMoviesEntity(new AccountEntity(), 1L)));

        try (MockedStatic<AccountService> accountServiceMock =
                     Mockito.mockStatic(AccountService.class)) {
            accountServiceMock.when(AccountService::getAccount)
                    .thenReturn(new Account(1L, "", " ", null, List.of()));

            // WHEN / THEN
            assertThrows(MovieAlreadyMarkedAsWatchedException.class, () ->
                    moviesService.markMovieAsWatched(1L));
        }
    }

    @Test
    void shouldReturnBestMoviesByYear() {
        // GIVEN
        Integer year = 2026;
        List<ShortMovie> mockMovies = List.of(
                new ShortMovie(1L,
                        "Avatar 3",
                        "Overview",
                        "/poster.jpg",
                        "/backdrop.jpg",
                        List.of(1L),
                        "en",
                        92.0,
                        LocalDate.of(2026, 1, 1),
                        false)
        );
        Mockito.when(moviesApiService.getBestMoviesByYear(year)).thenReturn(mockMovies);

        // WHEN
        List<ShortMovie> result = moviesService.getBestMoviesByYear(year);

        // THEN
        assertEquals(mockMovies, result);
        Mockito.verify(moviesApiService).getBestMoviesByYear(year);
    }

    @Test
    void shouldPropagateExceptionWhenApiServiceFails() {
        // GIVEN
        Integer year = 2026;
        Mockito.when(moviesApiService.getBestMoviesByYear(year))
                .thenThrow(new nextoo.academy.mymovies.exceptions.TheMovieDbFetchException("API Error"));

        // WHEN / THEN
        assertThrows(nextoo.academy.mymovies.exceptions.TheMovieDbFetchException.class, () ->
                moviesService.getBestMoviesByYear(year));
    }
}
