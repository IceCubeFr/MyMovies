package nextoo.academy.mymovies.model;

import java.util.List;
import java.util.stream.Collectors;

public record Preferences(
        Long genre,
        List<Integer> keyWords,
        List<Integer> persons,
        Boolean adultOnly
) {
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String resultKeywords = keyWords == null ? "" : keyWords.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));
        if(!resultKeywords.isEmpty()) {
            sb.append("&with_keyword=").append(resultKeywords);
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
