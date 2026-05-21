package nextoo.academy.mymovies.service.external;

import nextoo.academy.mymovies.exceptions.DataNotFoundException;
import nextoo.academy.mymovies.exceptions.TheMovieDbFetchException;
import nextoo.academy.mymovies.model.*;
import nextoo.academy.mymovies.service.external.dto.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.io.IOException;
import java.util.List;

@Service
public class MoviesApiService {
    private static final Logger LOGGER = LoggerFactory.getLogger(MoviesApiService.class);
    public static final String API_KEY_LAST_ARG = "&api_key=";
    private final RestClient restClient;

    @Value("${api.themoviedb.url}")
    private String rootUrl;

    @Value("${api.themoviedb.key}")
    private String apiKey;

    public MoviesApiService(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<Genre> getAllGenres() {
        LOGGER.info("Fetching all genres");
        ResponseEntity<GenreListDTO> res = fetchAPI("genre/movie/list?api_key=" + apiKey,
                GenreListDTO.class);
        if (res.getStatusCode().is2xxSuccessful() && res.getBody() != null) {
            return GenresMapper.listToModel(res.getBody());
        }
        throw new TheMovieDbFetchException("Erreur à la récupération des genres : code " + res.getStatusCode() + " - " + res.getBody());
    }

    public List<KeyWord> getKeywordsByIdList(List<Long> ids) {
        LOGGER.info("Fetching keywords by id");
        return ids.stream()
                .map(this::getKeywordById)
                .toList();
    }

    public KeyWord getKeywordById(Long id) throws TheMovieDbFetchException {
        ResponseEntity<KeyWordDTO> res = fetchAPI("keyword/" + id + "?api_key=" + apiKey,
                KeyWordDTO.class);
        if(res.getStatusCode().is2xxSuccessful() && res.getBody() != null) {
            return KeyWordMapper.mapToModel(res.getBody());
        }
        throw new TheMovieDbFetchException("Erreur à la récupération du keyword : code " + res.getStatusCode() + " - " + res.getBody());
    }

    public List<Person> getPersonsByIdList(List<Long> ids) {
        LOGGER.info("Fetching persons by id");
        return ids.stream()
                .map(this::getPersonById)
                .toList();
    }

    public Person getPersonById(Long id) throws TheMovieDbFetchException {
        ResponseEntity<PersonDTO> res = fetchAPI("person/" + id + "?api_key=" + apiKey,
                PersonDTO.class);
        if(res.getStatusCode().is2xxSuccessful() && res.getBody() != null) {
            return PersonMapper.toModel(res.getBody());
        }
        throw new TheMovieDbFetchException("Erreur à la récupération du keyword : code " + res.getStatusCode() + " - " + res.getBody());
    }

    public List<KeyWord> getKeyWordsMatching(String query) {
        LOGGER.info("Fetching key words");
        ResponseEntity<KeyWordSearchDTO> res = fetchAPI("search/keyword?query=" + query + API_KEY_LAST_ARG + apiKey,
                KeyWordSearchDTO.class);
        if (res.getStatusCode().is2xxSuccessful() && res.getBody() != null) {
            return KeyWordMapper.listToModel(res.getBody());
        }
        throw new TheMovieDbFetchException("Erreur à la récupération des mots clés : code " + res.getStatusCode() + " - " + res.getBody());
    }

    public List<Person> getPersonsMatching(String query, boolean acceptAdults) {
        LOGGER.info("Fetching persons");
        ResponseEntity<PersonListDTO> res = fetchAPI("search/person?query=" + query + "&include_adults=" + acceptAdults + API_KEY_LAST_ARG + apiKey,
                PersonListDTO.class);
        if (res.getStatusCode().is2xxSuccessful() && res.getBody() != null) {
            return PersonMapper.listToModel(res.getBody());
        }
        throw new TheMovieDbFetchException("Erreur à la récupération des personnes : code " + res.getStatusCode() + " - " + res.getBody());
    }

    public List<ShortMovie> getMoviesWithPreference(Preferences pref) {
        return this.getMoviesWithPreference(pref, 1);
    }

    public List<ShortMovie> getMoviesWithPreference(Preferences pref, int page) {
        LOGGER.info("Fetching movies with pref = {}", pref);
        ResponseEntity<MovieSearchResultDTO> res = fetchAPI("discover/movie?" + pref.toString() + "&sort_by=popularity.desc&page=" + page + API_KEY_LAST_ARG + apiKey,
                MovieSearchResultDTO.class);
        if (res.getStatusCode().is2xxSuccessful() && res.getBody() != null) {
            return ShortMovieMapper.listToModel(res.getBody());
        }
        throw new TheMovieDbFetchException("Erreur à la récupération des films : code " + res.getStatusCode() + " - " + res.getBody());
    }

    public List<ShortMovie> getBestMoviesByYear(Integer year) {
        LOGGER.info("Fetching best movies by year");
        ResponseEntity<MovieSearchResultDTO> res =
                fetchAPI("discover/movie?sort_by=vote_average.desc&vote_count.gte=1000&primary_release_year=" + year + API_KEY_LAST_ARG + apiKey,
                MovieSearchResultDTO.class);
        if(res.getStatusCode().is2xxSuccessful() && res.getBody() != null) {
            return ShortMovieMapper.listToModel(res.getBody());
        }
        throw new TheMovieDbFetchException("Erreur à la récupération des meilleurs films : code " + res.getStatusCode() + " - " + res.getBody());
    }

    public Movie getMovieById(Long id) {
        LOGGER.info("Fetching movie");
        ResponseEntity<MovieDTO> res = fetchAPI("movie/" + id + "?append_to_response=keywords,credits&api_key=" + apiKey,
                MovieDTO.class);
        if (res.getStatusCode().is2xxSuccessful() && res.getBody() != null) {
            LOGGER.info("Fetching movie with id {} and body {}", id, res.getBody());
            return MovieMapper.toModel(res.getBody());
        }
        throw new TheMovieDbFetchException("Erreur à la récupération du film " + id + " : code " + res.getStatusCode() + " - " + res.getBody());
    }

    private <T> ResponseEntity<T> fetchAPI(String endpoint, Class<T> responseType) {
        return restClient.get()
                .uri(rootUrl + endpoint)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (_, response) -> manage400Error(response))
                .toEntity(responseType);
    }

    private void manage400Error(ClientHttpResponse response) throws IOException {
        if(response.getStatusCode().equals(HttpStatus.NOT_FOUND)) {
            throw new DataNotFoundException("The requested resource was not found");
        }
        throw new TheMovieDbFetchException("Error processing request : " + response.getStatusText());
    }
}
