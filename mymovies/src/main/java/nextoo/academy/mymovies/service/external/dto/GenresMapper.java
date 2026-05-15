package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.Genre;

import java.util.List;

public class GenresMapper {
    public static Genre toModel(GenreDTO genreDTO) {
        return new Genre(
                genreDTO.id(),
                genreDTO.name()
        );
    }

    public static List<Genre> listToModel(GenreListDTO genreListDTO) {
        return genreListDTO.genres().stream()
                .map(GenresMapper::toModel)
                .toList();
    }
}
