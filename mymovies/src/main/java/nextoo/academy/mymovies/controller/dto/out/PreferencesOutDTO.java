package nextoo.academy.mymovies.controller.dto.out;

import nextoo.academy.mymovies.model.KeyWord;
import nextoo.academy.mymovies.model.Person;

import java.util.List;

public record PreferencesOutDTO(
        Long genre,
        List<KeyWord> keyWords,
        List<Person> persons,
        Boolean adultOnly
) {
}
