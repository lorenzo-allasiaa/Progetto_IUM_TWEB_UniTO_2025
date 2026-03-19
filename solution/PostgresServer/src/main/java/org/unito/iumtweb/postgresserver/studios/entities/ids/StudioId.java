package org.unito.iumtweb.postgresserver.studios.entities.ids;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.unito.iumtweb.postgresserver.studios.entities.Studio;

/**
 * Represents the identifier of a {@link Studio} entity.
 */
@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class StudioId {
    private Integer movieId;
    private String name;
}
