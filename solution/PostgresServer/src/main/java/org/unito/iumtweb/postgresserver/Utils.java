package org.unito.iumtweb.postgresserver;

import org.springframework.data.domain.Page;

/**
 * Provides utilities function that are shared throughout the entire
 * {@link PostgresServerApplication}.
 */
public final class Utils {
    private Utils() {
        throw new RuntimeException("Static class cannot be instantiated");
    }

    /**
     * Constructs a string representation of a movie's duration in hours and
     * minutes.
     *
     * @param duration the duration of the movie in minutes.
     * @return a formatted string representing the duration in "{%d}h {%d}min"
     *         format, or {@code null} if the input is null.
     */
    public static String buildDuration(Integer duration) {
        if (duration == null)
            return null;

        var hours = duration / 60;
        var minutes = duration % 60;

        var durationString = "";

        if (hours > 0)
            durationString += hours + "h ";

        if (minutes > 0)
            durationString += minutes + "min";

        return durationString.trim();
    }

    /**
     * Calculates the number of remaining elements in the current page.
     *
     * @param page the current page.
     * @return the number of remaining elements in the page.
     */
    public static long getRemainingElementsInPage(Page<?> page) {
        long totalElements = page.getTotalElements();
        long currentElements = page.getNumberOfElements();
        return totalElements - ((long) page.getNumber() * page.getSize() + currentElements);
    }
}
