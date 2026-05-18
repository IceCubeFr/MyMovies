package nextoo.academy.mymovies.model;

import java.time.LocalDate;
import java.util.List;

public record Movie(
        Long id,
        String title,
        String tagline,
        String overview,
        String posterPath,
        String backdropPath,
        MovieCollection movieCollections,
        Long budget,
        Long revenue,
        List<Genre> genres,
        String homepage,
        String language,
        Double popularity,
        List<Production> producers,
        LocalDate released,
        List<KeyWord> keywords,
        List<Person> cast,
        boolean adultOnly
) {
}
