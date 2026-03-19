package org.unito.iumtweb.postgresserver.movies.entities.ids;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.unito.iumtweb.postgresserver.movies.entities.Language;

/**
 * Represents the identifier of a {@link Language} entity.
 */
@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class LanguageId {
    private Integer movieId;
    private String type;
    private String language;
}
