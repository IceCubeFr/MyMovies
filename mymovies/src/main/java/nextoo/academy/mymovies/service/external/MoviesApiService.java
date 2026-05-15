package nextoo.academy.mymovies.service.external;

import nextoo.academy.mymovies.exceptions.TheMovieDbFetchException;
import nextoo.academy.mymovies.model.Genre;
import nextoo.academy.mymovies.service.external.dto.GenreDTO;
import nextoo.academy.mymovies.service.external.dto.GenreListDTO;
import nextoo.academy.mymovies.service.external.dto.GenresMapper;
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
        LOGGER.info("Fetching all genres, apikey = " + apiKey + " rootUrl = " + rootUrl);
        ResponseEntity<GenreListDTO> res = restClient.get()
                .uri(rootUrl + "genre/movie/list?api_key=" + apiKey)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .toEntity(GenreListDTO.class);
        if (res.getStatusCode().is2xxSuccessful() && res.getBody() != null) {
            return GenresMapper.listToModel(res.getBody());
        }
        throw new TheMovieDbFetchException("Erreur à la récupération des genres : code " + res.getStatusCode() + " - " + res.getBody());
    }
}
