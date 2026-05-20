package nextoo.academy.mymovies.controller.dto.out;

public record AccountOutDTO(
        String username,
        String password,
        PreferencesOutDTO preferences
) {
}
