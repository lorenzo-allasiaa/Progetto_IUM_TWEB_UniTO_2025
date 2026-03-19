package org.unito.iumtweb.postgresserver.movies.entities.ids;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.unito.iumtweb.postgresserver.movies.entities.Genre;

/**
 * Represents the identifier of a {@link Genre} entity.
 */
@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class GenreId {
    private Integer movieId;
    private String name;
}
