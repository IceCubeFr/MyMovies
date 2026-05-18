package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.Genre;

import java.util.List;

public class GenresMapper {
    private GenresMapper() {
    }

    public static Genre toModel(GenreDTO genreDTO) {
        return new Genre(
                genreDTO.id(),
                genreDTO.name()
        );
    }

    public static List<Genre> listToModel(GenreListDTO genreListDTO) {
        return listToModel(genreListDTO.genres());
    }

    public static List<Genre> listToModel(List<GenreDTO> list) {
        return list.stream()
                .map(GenresMapper::toModel)
                .toList();
    }
}
