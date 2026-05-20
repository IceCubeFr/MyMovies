package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.ShortMovie;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static nextoo.academy.mymovies.utils.LinkManager.IMAGE_BASE_URL;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ShortMovieMapperTest {

    @Test
    void shouldMapDtoToModel() {
        // GIVEN
        ShortMovieDTO dto = new ShortMovieDTO(
                1L,
                "Inception",
                "A thief steals corporate secrets...",
                "/poster.jpg",
                "/backdrop.jpg",
                List.of(1L, 3L),
                "en",
                99.0,
                LocalDate.of(2000, 1, 1),
                false
        );
        // WHEN
        ShortMovie result = ShortMovieMapper.toModel(dto);
        // THEN
        ShortMovie expected = new ShortMovie(
                1L,
                "Inception",
                "A thief steals corporate secrets...",
                IMAGE_BASE_URL + "/poster.jpg",
                IMAGE_BASE_URL + "/backdrop.jpg",
                List.of(1L, 3L),
                "en",
                99.0,
                LocalDate.of(2000, 1, 1),
                false
        );
        assertEquals(expected, result);
    }

    @Test
    void shouldMapMovieSearchResultToModel() {
        // GIVEN
        MovieSearchResultDTO searchResultDto = new MovieSearchResultDTO(List.of(
                new ShortMovieDTO(1L,
                        "Inception",
                        "Overview",
                        "/poster.jpg",
                        "/backdrop.jpg",
                        List.of(1L, 3L),
                        "en",
                        99.0,
                        LocalDate.of(2000, 1, 1),
                        false)
        ));
        // WHEN
        List<ShortMovie> result = ShortMovieMapper.listToModel(searchResultDto);
        // THEN
        List<ShortMovie> expected = List.of(
                new ShortMovie(1L,
                        "Inception",
                        "Overview",
                        IMAGE_BASE_URL + "/poster.jpg",
                        IMAGE_BASE_URL + "/backdrop.jpg",
                        List.of(1L, 3L),
                        "en",
                        99.0,
                        LocalDate.of(2000, 1, 1),
                        false)
        );
        assertEquals(expected, result);
    }
}