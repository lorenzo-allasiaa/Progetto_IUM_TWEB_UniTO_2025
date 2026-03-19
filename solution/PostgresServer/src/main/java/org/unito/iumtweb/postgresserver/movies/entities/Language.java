package org.unito.iumtweb.postgresserver.movies.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;
import org.unito.iumtweb.postgresserver.movies.entities.ids.LanguageId;
import jakarta.validation.constraints.*;

/**
 * Represents a language entity in the {@code languages} database table.
 */
@Entity
@Table(name = "languages")
@IdClass(LanguageId.class)
@Check(constraints = "type <> '' AND language <> ''")
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class Language {
    /**
     * The id of the movie this language data refers to.
     */
    @Id
    @Column(name = "movie_id")
    @Nonnull
    @Min(0)
    private Integer movieId;

    /**
     * The type of language.
     */
    @Id
    @Column(name = "type", columnDefinition = "TEXT")
    @Nonnull
    @NotBlank
    private String type;

    /**
     * The language name.
     */
    @Id
    @Column(name = "language", columnDefinition = "TEXT")
    @Nonnull
    @NotBlank
    private String language;

    /**
     * The movie this language data refers to.
     */
    @ManyToOne
    @JoinColumn(name = "movie_id", referencedColumnName = "id", nullable = false)
    @Nonnull
    private Movie movie;
}