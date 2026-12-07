package com.esprit.devops;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Hello world!
 */
public class App {
    private static final Logger LOGGER = Logger.getLogger(App.class.getName());

    public static void main(String[] args) {
        if (LOGGER.isLoggable(Level.INFO)) {
            LOGGER.info(buildGreeting(args));
        }
    }

    public static String buildGreeting(String[] args) {
        if (args != null && args.length > 0 && args[0] != null && !args[0].isBlank()) {
            return "Hello, " + args[0].trim() + "!";
        }
        return "Hello World!";
    }
}
