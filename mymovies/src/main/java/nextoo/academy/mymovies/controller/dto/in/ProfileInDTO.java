package nextoo.academy.mymovies.controller.dto.in;

import java.util.List;

public record ProfileInDTO(
        Long genre,
        List<Long> people,
        List<Long> keywords,
        Boolean adultOnly
) {
}
