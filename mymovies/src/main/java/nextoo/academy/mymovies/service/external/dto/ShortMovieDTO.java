package nextoo.academy.mymovies.service.external.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;

public record ShortMovieDTO(@JsonProperty("id") Long id,
                            @JsonProperty("original_title") String title,
                            @JsonProperty("overview") String overview,
                            @JsonProperty("poster_path") String posterPath,
                            @JsonProperty("backdrop_path") String backdropPath,
                            @JsonProperty("genre_ids") List<Long> genres,
                            @JsonProperty("original_language") String language,
                            @JsonProperty("popularity") Double popularity,
                            @JsonProperty("release_date") LocalDate released,
                            @JsonProperty("adult") Boolean adultOnly) {
}
