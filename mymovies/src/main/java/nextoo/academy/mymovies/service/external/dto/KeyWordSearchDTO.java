package nextoo.academy.mymovies.service.external.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record KeyWordSearchDTO(
        @JsonProperty("results") List<KeyWordDTO> keywords
) {
}
