package org.unito.iumtweb.postgresserver.search;

/**
 * Enum representing the different types of search filters available.
 */
public enum SearchFilter {
    /**
     * Represents a search filter that includes all types of entities.
     */
    ALL,

    /**
     * Represents a search filter that includes only movies.
     */
    MOVIES,

    /**
     * Represents a search filter that includes only people.
     */
    PEOPLE,

    /**
     * Represents a search filter that includes only studios.
     */
    STUDIOS
}
