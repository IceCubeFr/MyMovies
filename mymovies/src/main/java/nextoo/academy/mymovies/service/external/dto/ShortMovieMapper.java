package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.ShortMovie;

import java.util.List;

import static nextoo.academy.mymovies.utils.LinkManager.IMAGE_BASE_URL;

public class ShortMovieMapper {
    private ShortMovieMapper() {
    }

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
