package nextoo.academy.mymovies.service.external;

import nextoo.academy.mymovies.exceptions.TheMovieDbFetchException;
import nextoo.academy.mymovies.model.Genre;
import nextoo.academy.mymovies.model.KeyWord;
import nextoo.academy.mymovies.model.Person;
import nextoo.academy.mymovies.service.external.dto.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class MoviesApiService {
    private static final Logger LOGGER = LoggerFactory.getLogger(MoviesApiService.class);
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

    public List<KeyWord> getKeyWordsMatching(String query) {
        LOGGER.info("Fetching key words");
        ResponseEntity<KeyWordSearchDTO> res = fetchAPI("search/keyword?query=" + query + "&api_key=" + apiKey,
                KeyWordSearchDTO.class);
        if (res.getStatusCode().is2xxSuccessful() && res.getBody() != null) {
            return KeyWordMapper.listToModel(res.getBody());
        }
        throw new TheMovieDbFetchException("Erreur à la récupération des mots clés : code " + res.getStatusCode() + " - " + res.getBody());
    }

    public List<Person> getPersonsMatching(String query, boolean acceptAdults) {
        LOGGER.info("Fetching persons");
        ResponseEntity<PersonListDTO> res = fetchAPI("search/person?query=" + query + "&include_adults=" + acceptAdults + "&api_key=" + apiKey,
                PersonListDTO.class);
        if (res.getStatusCode().is2xxSuccessful() && res.getBody() != null) {
            return PersonMapper.listToModel(res.getBody());
        }
        throw new TheMovieDbFetchException("Erreur à la récupération des personnes : code " + res.getStatusCode() + " - " + res.getBody());
    }

    private <T> ResponseEntity<T> fetchAPI(String endpoint, Class<T> responseType) {
        return restClient.get()
                .uri(rootUrl + endpoint)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .toEntity(responseType);
    }
}
