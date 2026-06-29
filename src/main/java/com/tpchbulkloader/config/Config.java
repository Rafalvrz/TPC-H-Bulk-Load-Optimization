package com.tpchbulkloader.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Provides access to the application's configuration.
 *
 * <p>This class implements the Singleton design pattern to ensure that only one
 * instance exists during the application's lifecycle.</p>
 *
 */

public final class Config {

    /**
     * Stores the application's configuration properties loaded from
     * the {@code config.properties} file.
     */
    private final Properties properties = new Properties();
    /**
     * The single instance of the {@code Config} class
     *
     */
    private static final Config INSTANCE = new Config();

    /**
     * Prevents external instantiation of the class.
     *
     */
    private Config() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException("config.properties file not found.");
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration file.", e);
        }
    }

    /**
     * Returns the single instance of the {@code Config} class
     *
     * @return the singleton instance of {@code Config}.
     *
     */
    public static Config getInstance() {
        return INSTANCE;
    }

    /**
     * Returns the value associated with the specified configuration key.
     *
     * @param key the configuration property key.
     * @return the value associated with the specified key, or {@code null}
     * if the key does not exist.
     */
    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}
