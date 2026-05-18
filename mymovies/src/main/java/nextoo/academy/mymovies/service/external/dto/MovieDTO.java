package nextoo.academy.mymovies.service.external.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public record MovieDTO(@JsonProperty("id") Long id,
                       @JsonProperty("title") String title,
                       @JsonProperty("tagline") String tagline,
                       @JsonProperty("overview") String overview,
                       @JsonProperty("poster_path") String posterPath,
                       @JsonProperty("backdrop_path") String backdropPath,
                       @JsonProperty("belongs_to_collection") MovieCollectionDTO movieCollections,
                       @JsonProperty("budget") Long budget,
                       @JsonProperty("revenue") Long revenue,
                       @JsonProperty("genres") List<GenreDTO> genres,
                       @JsonProperty("homepage") String homepage,
                       @JsonProperty("original_language") String language,
                       @JsonProperty("popularity") Double popularity,
                       @JsonProperty("production_companies") List<ProductionDTO> producers,
                       @JsonProperty("release_date") LocalDate released,
                       @JsonProperty("keywords") Map<String, List<KeyWordDTO>> keywords,
                       @JsonProperty("credits") Map<String, List<PersonDTO>> cast,
                       @JsonProperty("adult") Boolean adultOnly) {
}
