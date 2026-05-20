package nextoo.academy.mymovies.controller.dto.in;

import nextoo.academy.mymovies.controller.dto.out.PreferencesOutDTO;

public record AccountInDTO(
        String username,
        String password,
        PreferencesOutDTO preferences
) {
}
