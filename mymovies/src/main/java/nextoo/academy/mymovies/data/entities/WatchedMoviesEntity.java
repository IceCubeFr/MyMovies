package nextoo.academy.mymovies.data.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@IdClass(WatchedMoviesId.class)
public class WatchedMoviesEntity {
    @Id
    @MapsId
    @ManyToOne
    @JoinColumn(name = "id_account", referencedColumnName = "id")
    AccountEntity account;

    @Id
    @MapsId
    Long movieId;
}
