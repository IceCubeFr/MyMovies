package nextoo.academy.mymovies.service.external.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record PersonDTO(
        @JsonProperty("id") Integer id,
        @JsonProperty("name") String name,
        @JsonProperty("original_name") String originalName,
        @JsonProperty("known_for_department") String knownForActivity,
        @JsonProperty("adult") Boolean playingInAdultMovies,
        @JsonProperty("popularity") Double popularity,
        @JsonProperty("profile_path") String imageUrl,
        @JsonProperty("known_for") List<PersonMovieDTO> knownForMoviesId
) {
}
