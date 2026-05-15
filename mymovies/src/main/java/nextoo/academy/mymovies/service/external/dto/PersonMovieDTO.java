package nextoo.academy.mymovies.service.external.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record PersonMovieDTO(
        @JsonProperty("id") Integer id
) {
}
