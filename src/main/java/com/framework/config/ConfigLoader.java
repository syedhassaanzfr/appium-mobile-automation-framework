package com.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Layered configuration: config.properties -> platform properties -> -D system properties.
 * System properties always win, so any value can be overridden from the CLI/CI, e.g.
 * mvn test -Ddevice.name=Pixel_8
 */
public final class ConfigLoader {

    // Cached per platform so android and ios suites can run in the same JVM.
    private static final Map<String, Properties> CACHE = new ConcurrentHashMap<>();

    private ConfigLoader() {
    }

    public static String get(String key) {
        String fromSystem = System.getProperty(key);
        if (fromSystem != null && !fromSystem.isBlank()) {
            return fromSystem;
        }
        return load().getProperty(key);
    }

    public static String get(String key, String defaultValue) {
        String value = get(key);
        return value != null ? value : defaultValue;
    }

    public static String getRequired(String key) {
        String value = get(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                "Missing required config key '" + key + "'. Set it in a properties file or pass -D" + key + "=…");
        }
        return value;
    }

    public static String platform() {
        return get("platform", "android").toLowerCase();
    }

    private static Properties load() {
        return CACHE.computeIfAbsent(platform(), platform -> {
            Properties merged = new Properties();
            loadInto(merged, "config/config.properties");
            loadInto(merged, "config/" + platform + ".properties");
            return merged;
        });
    }

    private static void loadInto(Properties target, String resource) {
        try (InputStream in = ConfigLoader.class.getClassLoader().getResourceAsStream(resource)) {
            if (in == null) {
                throw new IllegalStateException("Config resource not found on classpath: " + resource);
            }
            target.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read config resource: " + resource, e);
        }
    }
}
