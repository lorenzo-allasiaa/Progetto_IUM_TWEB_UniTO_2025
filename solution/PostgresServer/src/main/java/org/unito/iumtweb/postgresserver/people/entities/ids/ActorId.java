package org.unito.iumtweb.postgresserver.people.entities.ids;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.unito.iumtweb.postgresserver.people.entities.Actor;

/**
 * Represents the identifier of an {@link Actor} entity.
 */
@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class ActorId {
    private Integer movieId;
    private String name;
    private String role;
}
