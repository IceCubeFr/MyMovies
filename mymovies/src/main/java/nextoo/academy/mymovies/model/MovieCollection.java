package nextoo.academy.mymovies.model;

public record MovieCollection(
        Long id,
        String name,
        String posterPath,
        String backdropPath
) {
}
