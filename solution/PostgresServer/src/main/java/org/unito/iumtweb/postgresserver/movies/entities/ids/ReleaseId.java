package org.unito.iumtweb.postgresserver.movies.entities.ids;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.unito.iumtweb.postgresserver.movies.entities.Release;

import java.time.LocalDate;

/**
 * Represents the identifier of a {@link Release} entity.
 */
@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class ReleaseId {
    private Integer movieId;
    private String country;
    private LocalDate date;
    private String type;
}
