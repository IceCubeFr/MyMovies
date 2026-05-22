package nextoo.academy.mymovies.service.external;

import nextoo.academy.mymovies.exceptions.TheMovieDbFetchException;
import nextoo.academy.mymovies.model.*;
import nextoo.academy.mymovies.service.external.dto.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static nextoo.academy.mymovies.utils.LinkManager.IMAGE_BASE_URL;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class MoviesApiServiceTest {

    @Mock
    private RestClient restClient;

    @InjectMocks
    private MoviesApiService moviesApiService;

    @Test
    void shouldGetAllGenres() {
        // GIVEN
        ResponseEntity<GenreListDTO> response = ResponseEntity.of(Optional.of(
                new GenreListDTO(List.of(new GenreDTO(1, "genre")))));
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(GenreListDTO.class)).thenReturn(response);

        // WHEN
        List<Genre> result = moviesApiService.getAllGenres();

        // THEN
        List<Genre> expected = List.of(new Genre(1, "genre"));
        assertEquals(expected, result);
    }

    @Test
    void shouldThrowErrorIfGenreApiResponseEmpty() {
        // GIVEN
        ResponseEntity<GenreListDTO> response = ResponseEntity.of(Optional.empty());
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(GenreListDTO.class)).thenReturn(response);

        // WHEN / THEN
        assertThrows(TheMovieDbFetchException.class, () -> moviesApiService.getAllGenres());
    }

    @Test
    void shouldThrowErrorIfApiResponseNotSuccessful() {
        // GIVEN
        ResponseEntity<GenreListDTO> response = ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(GenreListDTO.class)).thenReturn(response);

        // WHEN / THEN
        assertThrows(TheMovieDbFetchException.class, () -> moviesApiService.getAllGenres());
    }

    @Test
    void shouldGetKeywordById() {
        // GIVEN
        KeyWordDTO dto = new KeyWordDTO(1, "action");
        ResponseEntity<KeyWordDTO> response = ResponseEntity.ok(dto);

        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(KeyWordDTO.class)).thenReturn(response);

        // WHEN
        KeyWord result = moviesApiService.getKeywordById(1L);

        // THEN
        KeyWord expected = new KeyWord(1, "action");
        assertEquals(expected, result);
    }

    @Test
    void shouldThrowErrorIfKeywordByIdResponseEmpty() {
        // GIVEN
        ResponseEntity<KeyWordDTO> response = ResponseEntity.status(HttpStatus.OK).build();
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(KeyWordDTO.class)).thenReturn(response);

        // WHEN / THEN
        assertThrows(TheMovieDbFetchException.class, () -> moviesApiService.getKeywordById(1L));
    }

    @Test
    void shouldThrowErrorIfKeywordByIdResponseNotSuccessful() {
        // GIVEN
        ResponseEntity<KeyWordDTO> response = ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(KeyWordDTO.class)).thenReturn(response);

        // WHEN / THEN
        assertThrows(TheMovieDbFetchException.class, () -> moviesApiService.getKeywordById(1L));
    }

    @Test
    void shouldGetKeywordsByIdList() {
        // GIVEN
        KeyWordDTO dto1 = new KeyWordDTO(1, "action");
        KeyWordDTO dto2 = new KeyWordDTO(2, "sci-fi");

        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(KeyWordDTO.class))
                .thenReturn(ResponseEntity.ok(dto1))
                .thenReturn(ResponseEntity.ok(dto2));

        // WHEN
        List<KeyWord> result = moviesApiService.getKeywordsByIdList(List.of(1L, 2L));

        // THEN
        List<KeyWord> expected = List.of(
                new KeyWord(1, "action"),
                new KeyWord(2, "sci-fi")
        );
        assertEquals(expected, result);
    }

    @Test
    void shouldGetPersonById() {
        // GIVEN
        PersonDTO dto = new PersonDTO(1,
                "Nolan",
                "Christopher Nolan",
                null,
                false,
                10.0,
                null,
                List.of());
        ResponseEntity<PersonDTO> response = ResponseEntity.ok(dto);

        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(PersonDTO.class)).thenReturn(response);

        // WHEN
        Person result = moviesApiService.getPersonById(1L);

        // THEN
        Person expected = new Person(1,
                "Nolan",
                "Christopher Nolan",
                null,
                false,
                10.0,
                IMAGE_BASE_URL + null,
                List.of());
        assertEquals(expected, result);
    }

    @Test
    void shouldThrowErrorIfPersonByIdResponseEmpty() {
        // GIVEN
        ResponseEntity<PersonDTO> response = ResponseEntity.status(HttpStatus.OK).build();
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(PersonDTO.class)).thenReturn(response);

        // WHEN / THEN
        assertThrows(TheMovieDbFetchException.class, () -> moviesApiService.getPersonById(1L));
    }

    @Test
    void shouldThrowErrorIfPersonByIdResponseNotSuccessful() {
        // GIVEN
        ResponseEntity<PersonDTO> response = ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(PersonDTO.class)).thenReturn(response);

        // WHEN / THEN
        assertThrows(TheMovieDbFetchException.class, () -> moviesApiService.getPersonById(1L));
    }

    @Test
    void shouldGetPersonsByIdList() {
        // GIVEN
        PersonDTO dto1 = new PersonDTO(1,
                "Actor One",
                "OG One",
                null,
                false,
                10.0,
                null,
                List.of());
        PersonDTO dto2 = new PersonDTO(2,
                "Actor Two",
                "OG Two",
                null,
                false,
                12.0,
                null,
                List.of());

        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(PersonDTO.class))
                .thenReturn(ResponseEntity.ok(dto1))
                .thenReturn(ResponseEntity.ok(dto2));

        // WHEN
        List<Person> result = moviesApiService.getPersonsByIdList(List.of(1L, 2L));

        // THEN
        List<Person> expected = List.of(
                new Person(1,
                        "Actor One",
                        "OG One",
                        null,
                        false,
                        10.0,
                        IMAGE_BASE_URL + null,
                        List.of()),
                new Person(2,
                        "Actor Two",
                        "OG Two",
                        null,
                        false,
                        12.0,
                        IMAGE_BASE_URL + null,
                        List.of())
        );
        assertEquals(expected, result);
    }

    @Test
    void shouldGetKeyWordsByQuery() {
        // GIVEN
        ResponseEntity<KeyWordSearchDTO> response = ResponseEntity.of(Optional.of(
                new  KeyWordSearchDTO(List.of(new KeyWordDTO(1, "keyword")))
        ));
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(KeyWordSearchDTO.class)).thenReturn(response);

        // WHEN
        List<KeyWord> result = moviesApiService.getKeyWordsMatching("query");

        // THEN
        List<KeyWord> expected = List.of(new KeyWord(1, "keyword"));
        assertEquals(expected, result);
    }

    @Test
    void shouldThrowErrorIfKeywordApiResponseEmpty() {
        // GIVEN
        ResponseEntity<KeyWordSearchDTO> response = ResponseEntity.of(Optional.empty());
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(KeyWordSearchDTO.class)).thenReturn(response);

        // WHEN / THEN
        assertThrows(TheMovieDbFetchException.class, () -> moviesApiService.getKeyWordsMatching("query"));
    }

    @Test
    void shouldThrowErrorIfKeywordApiResponseNotSuccessful() {
        // GIVEN
        ResponseEntity<KeyWordSearchDTO> response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(KeyWordSearchDTO.class)).thenReturn(response);

        // WHEN / THEN
        assertThrows(TheMovieDbFetchException.class, () -> moviesApiService.getKeyWordsMatching("query"));
    }

    @Test
    void shouldGetPersonByQuery() {
        // GIVEN
        ResponseEntity<PersonListDTO> response = ResponseEntity.of(Optional.of(
                new PersonListDTO(List.of(
                        new PersonDTO(1,
                                "name",
                                "OG",
                                null,
                                false,
                                10.0,
                                null,
                                List.of()
                        )
                ))
        ));
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(PersonListDTO.class)).thenReturn(response);

        // WHEN
        List<Person> result = moviesApiService.getPersonsMatching("query", false);

        // THEN
        List<Person> expected = List.of(new Person(1,
                "name",
                "OG",
                null,
                false,
                10.0,
                IMAGE_BASE_URL + null,
                List.of()
        ));
        assertEquals(expected, result);
    }

    @Test
    void shouldThrowErrorIfPersonApiResponseEmpty() {
        // GIVEN
        ResponseEntity<PersonListDTO> response = ResponseEntity.of(Optional.empty());
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(PersonListDTO.class)).thenReturn(response);

        // WHEN / THEN
        assertThrows(TheMovieDbFetchException.class, () -> moviesApiService.getPersonsMatching("query",  false));
    }

    @Test
    void shouldThrowErrorIfPersonApiResponseNotSuccessful() {
        // GIVEN
        ResponseEntity<PersonListDTO> response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(PersonListDTO.class)).thenReturn(response);

        // WHEN / THEN
        assertThrows(TheMovieDbFetchException.class, () -> moviesApiService.getPersonsMatching("query", false));
    }

    @Test
    void shouldGetPersonByQueryWhenListKnownMoviesNull() {
        // GIVEN
        ResponseEntity<PersonListDTO> response = ResponseEntity.of(Optional.of(
                new PersonListDTO(List.of(
                        new PersonDTO(1,
                                "name",
                                "OG",
                                null,
                                false,
                                10.0,
                                null,
                                null
                        )
                ))
        ));
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(PersonListDTO.class)).thenReturn(response);

        // WHEN
        List<Person> result = moviesApiService.getPersonsMatching("query", false);

        // THEN
        List<Person> expected = List.of(new Person(1,
                "name",
                "OG",
                null,
                false,
                10.0,
                IMAGE_BASE_URL + null,
                List.of()
        ));
        assertEquals(expected, result);
    }

    @Test
    void shouldReturnMoviesByPreferences() {
        Preferences preferences = new Preferences(1L, 10L, List.of(), List.of(), false);
        List<ShortMovieDTO> shortMovies = List.of(
                new ShortMovieDTO(1L,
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
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(MovieSearchResultDTO.class))
                .thenReturn(ResponseEntity.of(
                        Optional.of(new MovieSearchResultDTO(shortMovies))));

        // WHEN
        List<ShortMovie> result = moviesApiService.getMoviesWithPreference(preferences);

        // THEN
        List<ShortMovie> expected = List.of(
                new ShortMovie(1L,
                        "Inception",
                        "Overview",
                        IMAGE_BASE_URL + "/poster.jpg",
                        IMAGE_BASE_URL + "/backdrop.jpg",
                        List.of(1L),
                        "en",
                        95.0,
                        LocalDate.of(2000, 1, 1),
                        false)
        );
        assertEquals(expected, result);
    }

    @Test
    void shouldThrowErrorIfMovieBodyNull() {
        Preferences preferences = new Preferences(1L, 10L, List.of(), List.of(), false);
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(MovieSearchResultDTO.class))
                .thenReturn(ResponseEntity.of(
                        Optional.empty()));

        // WHEN / THEN
        assertThrows(TheMovieDbFetchException.class, () -> moviesApiService.getMoviesWithPreference(preferences));
    }

    @Test
    void shouldThrowErrorIfMovieRequestNotSuccessful() {
        Preferences preferences = new Preferences(1L, 10L, List.of(), List.of(), false);
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(MovieSearchResultDTO.class))
                .thenReturn(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build());

        // WHEN / THEN
        assertThrows(TheMovieDbFetchException.class, () -> moviesApiService.getMoviesWithPreference(preferences));
    }

    @Test
    void shouldReturnMovieById() {
        // GIVEN
        MovieDTO movie = new MovieDTO(
                42L,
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
                Map.of("keywords", List.of()),
                Map.of("cast", List.of()),
                false
        );
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(MovieDTO.class))
                .thenReturn(ResponseEntity.of(
                        Optional.of(movie)));

        // WHEN
        Movie result = moviesApiService.getMovieById(42L);

        // THEN
        Movie expected = new Movie(
                42L,
                "Inception",
                "Tagline",
                "Overview",
                IMAGE_BASE_URL + "/poster.jpg",
                IMAGE_BASE_URL + "/backdrop.jpg",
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
        assertEquals(expected, result);
    }

    @Test
    void shouldReturnBestMoviesByYear() {
        // GIVEN
        Integer year = 2026;
        List<ShortMovieDTO> shortMovies = List.of(
                new ShortMovieDTO(1L,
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

        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(MovieSearchResultDTO.class))
                .thenReturn(ResponseEntity.ok(new MovieSearchResultDTO(shortMovies)));

        // WHEN
        List<ShortMovie> result = moviesApiService.getBestMoviesByYear(year);

        // THEN
        List<ShortMovie> expected = List.of(
                new ShortMovie(1L,
                        "Avatar 3",
                        "Overview",
                        IMAGE_BASE_URL + "/poster.jpg",
                        IMAGE_BASE_URL + "/backdrop.jpg",
                        List.of(1L),
                        "en",
                        92.0,
                        LocalDate.of(2026, 1, 1),
                        false)
        );
        assertEquals(expected, result);
    }

    @Test
    void shouldThrowTheMovieDbFetchExceptionWhenBestMoviesByYearFails() {
        // GIVEN
        Integer year = 2026;
        RestClient.ResponseSpec responseSpec = initApiRequest();
        Mockito.when(responseSpec.toEntity(MovieSearchResultDTO.class))
                .thenReturn(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build());

        // WHEN / THEN
        assertThrows(TheMovieDbFetchException.class, () -> moviesApiService.getBestMoviesByYear(year));
    }

    @Test
    void shouldThrowDataNotFoundExceptionWhenApiReturns404() {
        // GIVEN
        Integer year = 2026;
        RestClient.ResponseSpec responseSpec = initApiRequest();

        Mockito.when(responseSpec.toEntity(MovieSearchResultDTO.class))
                .thenThrow(new nextoo.academy.mymovies.exceptions.DataNotFoundException("The requested resource was not found"));

        // WHEN / THEN
        assertThrows(nextoo.academy.mymovies.exceptions.DataNotFoundException.class,
                () -> moviesApiService.getBestMoviesByYear(year));
    }

    private RestClient.ResponseSpec initApiRequest() {
        RestClient.RequestHeadersUriSpec requestHeadersUriSpec = Mockito.mock(RestClient.RequestHeadersUriSpec.class);
        Mockito.when(restClient.get()).thenReturn(requestHeadersUriSpec);
        RestClient.RequestHeadersSpec requestHeadersSpec = Mockito.mock(RestClient.RequestHeadersSpec.class);
        Mockito.when(requestHeadersUriSpec.uri(Mockito.anyString())).thenReturn(requestHeadersSpec);
        Mockito.when(requestHeadersSpec.accept(Mockito.any())).thenReturn(requestHeadersSpec);
        RestClient.ResponseSpec responseSpec = Mockito.mock(RestClient.ResponseSpec.class);
        Mockito.when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        Mockito.when(responseSpec.onStatus(Mockito.any(), Mockito.any())).thenReturn(responseSpec);
        return responseSpec;
    }
}
