package nextoo.academy.mymovies.service.external.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record MovieCollectionDTO(@JsonProperty("id") Long id,
                                 @JsonProperty("name") String name,
                                 @JsonProperty("poster_path") String posterPath,
                                 @JsonProperty("backdrop_path") String backdropPath) {
}
