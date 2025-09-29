package com.example.boot;

import org.springframework.stereotype.Component;

import org.springframework.core.env.Environment;


/**
 * More granular and provides more control over the application environment variables
 * in case there is some more logic required while initialising these values, we can
 * also add the logic related to which environment is being served and which application
 * .properties needs to be picked. 
 */
@Component
public class EnvReader {

    private final Environment env;

    // Environment is injected by Spring
    public EnvReader(Environment env) {
        this.env = env;
    }

    public void printProperties() {
        // String with default
        String appName = env.getProperty("app.name", "DefaultApp");
        System.out.println("app.name = " + appName);

        // Typed retrieval with conversion
        int port = env.getProperty("server.port", Integer.class, 8080);
        System.out.println("server.port = " + port);

        // Boolean with default
        boolean enabled = env.getProperty("feature.enabled", Boolean.class, false);
        System.out.println("feature.enabled = " + enabled);

        // You can still fetch raw property names
        String raw = env.getProperty("some.missing");
        System.out.println("some.missing = " + raw); // null if missing
    }
}
