package nextoo.academy.mymovies.model;

import java.time.LocalDate;
import java.util.List;

public record ShortMovie(Long id,
                         String title,
                         String overview,
                         String posterPath,
                         String backdropPath,
                         List<Long> genres,
                         String language,
                         Double popularity,
                         LocalDate released,
                         Boolean adultOnly) {
}
