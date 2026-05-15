package nextoo.academy.mymovies.model;

import java.util.List;

public record Person(
        int id,
        String name,
        String originalName,
        String mainActivity,
        boolean playingInAdultMovies,
        double popularity,
        String imagePath,
        List<Integer> knownForMoviesId
) {
}
