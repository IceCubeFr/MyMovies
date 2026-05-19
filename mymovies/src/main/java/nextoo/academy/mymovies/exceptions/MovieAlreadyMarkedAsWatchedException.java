package nextoo.academy.mymovies.exceptions;

public class MovieAlreadyMarkedAsWatchedException extends RuntimeException {
    public MovieAlreadyMarkedAsWatchedException(String message) {
        super(message);
    }
}
