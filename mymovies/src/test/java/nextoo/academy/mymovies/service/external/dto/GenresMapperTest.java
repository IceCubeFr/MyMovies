package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.Genre;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GenresMapperTest {
    @Test
    void shouldMapDtoToModel() {
        // GIVEN
        GenreDTO dto = new GenreDTO(1,"genre");
        // WHEN
        Genre result = GenresMapper.toModel(dto);
        // THEN
        Genre expected = new Genre(1,"genre");
        assertEquals(expected, result);
    }

    @Test
    void shouldMapListOfDtoToModel() {
        // GIVEN
        List<GenreDTO> dtoList = List.of(new GenreDTO(1,"genre"),
                new GenreDTO(2,"genre2"));
        // WHEN
        List<Genre> result = GenresMapper.listToModel(dtoList);
        // THEN
        List<Genre> expected = List.of(new Genre(1, "genre"),
                new Genre(2, "genre2"));
        assertEquals(expected, result);
    }

    @Test
    void shouldMapGenreListToModel() {
        // GIVEN
        GenreListDTO dtoList = new GenreListDTO(List.of(new GenreDTO(1,"genre"),
                new GenreDTO(2,"genre2")));
        // WHEN
        List<Genre> result = GenresMapper.listToModel(dtoList);
        // THEN
        List<Genre> expected = List.of(new Genre(1, "genre"),
                new Genre(2, "genre2"));
        assertEquals(expected, result);
    }
}
