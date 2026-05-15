package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.Person;

import java.util.List;

public class PersonMapper {
    public static Person toModel(PersonDTO personDTO) {
        return new Person(
                personDTO.id(),
                personDTO.name(),
                personDTO.originalName(),
                personDTO.knownForActivity(),
                personDTO.playingInAdultMovies(),
                personDTO.popularity(),
                personDTO.imageUrl(),
                personDTO.knownForMoviesId().stream()
                        .mapToInt(PersonMovieDTO::id)
                        .boxed().toList()
        );
    }

    public static List<Person> listToModel(PersonListDTO personListDTO) {
        return personListDTO.persons().stream()
                .map(PersonMapper::toModel)
                .toList();
    }
}
