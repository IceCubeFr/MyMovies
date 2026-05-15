package nextoo.academy.mymovies.service.external.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record PersonListDTO(
        @JsonProperty("results") List<PersonDTO> persons
) {
}
