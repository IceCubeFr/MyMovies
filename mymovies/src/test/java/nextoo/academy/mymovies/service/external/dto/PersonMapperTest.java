package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.Person;
import org.junit.jupiter.api.Test;

import java.util.List;

import static nextoo.academy.mymovies.utils.LinkManager.IMAGE_BASE_URL;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PersonMapperTest {

    @Test
    void shouldMapDtoToModel() {
        // GIVEN
        PersonDTO dto = new PersonDTO(
                10,
                "Tom Cruise",
                "Thomas Mapother",
                "Acting",
                false,
                85.5,
                "/path.jpg",
                List.of(new PersonMovieDTO(101),
                        new PersonMovieDTO(102))
        );
        // WHEN
        Person result = PersonMapper.toModel(dto);
        // THEN
        Person expected = new Person(
                10,
                "Tom Cruise",
                "Thomas Mapother",
                "Acting",
                false,
                85.5,
                IMAGE_BASE_URL + "/path.jpg",
                List.of(101, 102)
        );
        assertEquals(expected, result);
    }

    @Test
    void shouldMapDtoToModelWhenKnownForMoviesIsNull() {
        // GIVEN
        PersonDTO dto = new PersonDTO(
                10,
                "Tom Cruise",
                "Thomas Mapother",
                "Acting",
                false,
                85.5,
                "/path.jpg",
                null
        );
        // WHEN
        Person result = PersonMapper.toModel(dto);
        // THEN
        Person expected = new Person(
                10,
                "Tom Cruise",
                "Thomas Mapother",
                "Acting",
                false,
                85.5,
                IMAGE_BASE_URL + "/path.jpg",
                List.of()
        );
        assertEquals(expected, result);
    }

    @Test
    void shouldMapListOfDtoToModel() {
        // GIVEN
        List<PersonDTO> dtoList = List.of(
                new PersonDTO(10,
                        "Tom Cruise",
                        "Thomas Mapother",
                        "Acting",
                        false,
                        85.5,
                        "/path.jpg",
                        List.of())
        );
        // WHEN
        List<Person> result = PersonMapper.listToModel(dtoList);
        // THEN
        List<Person> expected = List.of(
                new Person(10,
                        "Tom Cruise",
                        "Thomas Mapother",
                        "Acting",
                        false,
                        85.5,
                        IMAGE_BASE_URL + "/path.jpg",
                        List.of())
        );
        assertEquals(expected, result);
    }
}