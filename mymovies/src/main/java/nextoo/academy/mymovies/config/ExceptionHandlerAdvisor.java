package nextoo.academy.mymovies.config;

import nextoo.academy.mymovies.exceptions.TheMovieDbFetchException;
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
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Fetching API error : " + e.getMessage());
    }
}
