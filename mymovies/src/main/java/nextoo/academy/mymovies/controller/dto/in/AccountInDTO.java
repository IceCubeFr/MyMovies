package nextoo.academy.mymovies.controller.dto.in;

import nextoo.academy.mymovies.model.Preferences;

public record AccountInDTO(
        String username,
        String password,
        Preferences preferences
) {
}
