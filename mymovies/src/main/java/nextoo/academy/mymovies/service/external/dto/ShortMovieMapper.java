package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.ShortMovie;

import java.util.List;

public class ShortMovieMapper {
    private ShortMovieMapper() {
    }

    private static final String IMAGE_BASE_URL = "https://image.tmdb.org/t/p/";

    public static ShortMovie toModel(ShortMovieDTO dto) {
        return new ShortMovie(dto.id(),
                dto.title(),
                dto.overview(),
                IMAGE_BASE_URL + dto.posterPath(),
                IMAGE_BASE_URL + dto.backdropPath(),
                dto.genres(),
                dto.language(),
                dto.popularity(),
                dto.released(),
                dto.adultOnly());
    }

    public static List<ShortMovie> listToModel(MovieSearchResultDTO dto) {
        return dto.movies().stream()
                .map(ShortMovieMapper::toModel)
                .toList();
    }
}
