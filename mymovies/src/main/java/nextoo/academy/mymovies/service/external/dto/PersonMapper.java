package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.Person;

import java.util.List;

import static nextoo.academy.mymovies.utils.LinkManager.IMAGE_BASE_URL;

public class PersonMapper {

    private PersonMapper() {
    }

    public static Person toModel(PersonDTO personDTO) {
        return new Person(
                personDTO.id(),
                personDTO.name(),
                personDTO.originalName(),
                personDTO.knownForActivity(),
                personDTO.playingInAdultMovies(),
                personDTO.popularity(),
                IMAGE_BASE_URL + personDTO.imageUrl(),
                personDTO.knownForMoviesId() == null ? List.of() :
                personDTO.knownForMoviesId().stream()
                        .mapToInt(PersonMovieDTO::id)
                        .boxed().toList()
        );
    }

    public static List<Person> listToModel(PersonListDTO personListDTO) {
        return listToModel(personListDTO.persons());
    }

    public static List<Person> listToModel(List<PersonDTO> personDTOList) {
        return personDTOList.stream()
                .map(PersonMapper::toModel)
                .toList();
    }
}
