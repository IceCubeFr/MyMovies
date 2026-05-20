package nextoo.academy.mymovies.model;

import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

public record Preferences (
        Long id,
        Long genre,
        List<Long> keyWords,
        List<Long> persons,
        Boolean adultOnly
) implements Serializable {
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String resultKeywords = keyWords == null ? "" : keyWords.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));
        if(!resultKeywords.isEmpty()) {
            sb.append("&with_keywords=").append(resultKeywords);
        }
        String resultPersons = persons == null ? "" : persons.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));
        if(!resultPersons.isEmpty()) {
            sb.append("&with_people=").append(resultPersons);
        }
        return "with_genres=" + (genre == null ? "" : genre) + sb.toString() + "&adult=" + Boolean.TRUE.equals(adultOnly);
    }
}
