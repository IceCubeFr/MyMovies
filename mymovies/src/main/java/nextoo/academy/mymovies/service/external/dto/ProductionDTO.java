package nextoo.academy.mymovies.service.external.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ProductionDTO(@JsonProperty("id") Long id,
                            @JsonProperty("logo_path") String logoPath,
                            @JsonProperty("name") String name,
                            @JsonProperty("origin_country") String country) {
}
