package org.unito.iumtweb.postgresserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Defines the entry point of the Postgres Server Application.
 */
@SpringBootApplication
public class PostgresServerApplication {
    /**
     * The entry point of the application.
     * 
     * @param args The command line arguments to be passed to the Spring Application
     *             instance.
     */
    public static void main(String[] args) {
        SpringApplication.run(PostgresServerApplication.class, args);
    }
}
