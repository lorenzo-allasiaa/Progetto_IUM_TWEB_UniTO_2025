package org.unito.iumtweb.postgresserver.people.entities.ids;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.unito.iumtweb.postgresserver.people.entities.Crew;

/**
 * Represents the identifier of an {@link Crew} entity.
 */
@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class CrewId {
    private Integer movieId;
    private String role;
    private String name;
}
