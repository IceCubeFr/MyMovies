package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.*;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static nextoo.academy.mymovies.utils.LinkManager.IMAGE_BASE_URL;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MovieMapperTest {

    @Test
    void shouldMapCollectionToModel() {
        // GIVEN
        MovieCollectionDTO dto = new MovieCollectionDTO(50L,
                "Avengers Collection",
                "/coll_p.jpg",
                "/coll_b.jpg");
        // WHEN
        MovieCollection result = MovieMapper.collectionToModel(dto);
        // THEN
        MovieCollection expected = new MovieCollection(50L,
                "Avengers Collection",
                IMAGE_BASE_URL + "/coll_p.jpg",
                IMAGE_BASE_URL + "/coll_b.jpg");
        assertEquals(expected, result);
    }

    @Test
    void shouldMapProductionToModel() {
        // GIVEN
        ProductionDTO dto = new ProductionDTO(1L,
                "/logo.png",
                "Marvel Studios",
                "US");
        // WHEN
        Production result = MovieMapper.productionToModel(dto);
        // THEN
        Production expected = new Production(1L,
                IMAGE_BASE_URL + "/logo.png",
                "Marvel Studios",
                "US");
        assertEquals(expected, result);
    }

    @Test
    void shouldMapFullMovieDtoToModel() {
        // GIVEN
        MovieDTO movieDto = initMovieDTO();

        // WHEN
        Movie result = MovieMapper.toModel(movieDto);

        // THEN
        Movie expected = new Movie(
                999L, "Iron Man", "I am Iron Man", "An industrialist builds an armor...", IMAGE_BASE_URL + "/poster.jpg", IMAGE_BASE_URL + "/backdrop.jpg",
                new MovieCollection(50L, "Collection", IMAGE_BASE_URL + "/cp.jpg", IMAGE_BASE_URL + "/cb.jpg"),
                140000000L, 585000000L,
                List.of(new Genre(1, "Action")),
                "https://ironman.com", "en", 88.5,
                List.of(new Production(1L, IMAGE_BASE_URL + "/logo.png", "Marvel", "US")),
                LocalDate.of(2000, 1, 1),
                List.of(new KeyWord(100, "superhero")),
                List.of(new Person(20, "Robert Downey Jr.", "RDJ", "Acting", false, 90.0, IMAGE_BASE_URL + "/rdj.jpg", List.of())),
                false
        );

        assertEquals(expected, result);
    }

    private static @NonNull MovieDTO initMovieDTO() {
        MovieCollectionDTO collectionDto = new MovieCollectionDTO(50L, "Collection", "/cp.jpg", "/cb.jpg");
        List<GenreDTO> genresDto = List.of(new GenreDTO(1, "Action"));
        List<ProductionDTO> productionDto = List.of(new ProductionDTO(1L, "/logo.png", "Marvel", "US"));

        Map<String, List<KeyWordDTO>> keywordsMap = Map.of("keywords", List.of(new KeyWordDTO(100, "superhero")));
        Map<String, List<PersonDTO>> castMap = Map.of("cast", List.of(
                new PersonDTO(20, "Robert Downey Jr.", "RDJ", "Acting", false, 90.0, "/rdj.jpg", List.of())
        ));

        return new MovieDTO(
                999L, "Iron Man", "I am Iron Man", "An industrialist builds an armor...", "/poster.jpg", "/backdrop.jpg",
                collectionDto, 140000000L, 585000000L, genresDto, "https://ironman.com", "en", 88.5,
                productionDto, LocalDate.of(2000, 1, 1), keywordsMap, castMap, false
        );
    }
}