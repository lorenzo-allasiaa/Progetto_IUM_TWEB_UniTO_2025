package org.unito.iumtweb.postgresserver.movies.entities.ids;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.unito.iumtweb.postgresserver.movies.entities.Country;

/**
 * Represents the identifier of a {@link Country} entity.
 */
@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class CountryId {
    private int movieId;
    private String country;
}
