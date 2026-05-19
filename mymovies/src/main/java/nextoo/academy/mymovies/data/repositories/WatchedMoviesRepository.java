package nextoo.academy.mymovies.data.repositories;

import nextoo.academy.mymovies.data.entities.WatchedMoviesEntity;
import nextoo.academy.mymovies.data.entities.WatchedMoviesId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WatchedMoviesRepository extends JpaRepository<WatchedMoviesEntity, WatchedMoviesId> {
    List<WatchedMoviesEntity> getWatchedMoviesByAccountId(Long accountId);
}
