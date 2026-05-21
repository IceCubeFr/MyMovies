package nextoo.academy.mymovies.config;

import nextoo.academy.mymovies.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandlerAdvisor {
    @ExceptionHandler({Exception.class})
    public ResponseEntity<String> handleException(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Huge error : " + e.getMessage());
    }

    @ExceptionHandler({RuntimeException.class})
    public ResponseEntity<String> handleRuntimeException(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error processing the requested data : " + e.getMessage());
    }

    @ExceptionHandler({TheMovieDbFetchException.class})
    public ResponseEntity<String> handleTheMovieDbFetchException(TheMovieDbFetchException e) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("Fetching API error : " + e.getMessage());
    }

    @ExceptionHandler({UserNotAuthenticatedException.class})
    public ResponseEntity<String> handleUserNotAuthenticatedException(UserNotAuthenticatedException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("You are not logged in : " + e.getMessage());
    }

    @ExceptionHandler({UserNotFoundException.class})
    public ResponseEntity<String> handleUserNotFoundException(UserNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found : " + e.getMessage());
    }

    @ExceptionHandler({DataNotFoundException.class})
    public ResponseEntity<String> handleDataNotFoundException(DataNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Data not found : " + e.getMessage());
    }

    @ExceptionHandler({MovieAlreadyMarkedAsWatchedException.class, UserAlreadyExistsException.class})
    public ResponseEntity<String> handleConflicts(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
}
