package nextoo.academy.mymovies.service.external.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record GenreListDTO(
        @JsonProperty("genres") List<GenreDTO> genres
) {
}
