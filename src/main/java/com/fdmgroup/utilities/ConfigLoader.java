package com.fdmgroup.utilities;

import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.InputStream;

public final class ConfigLoader {

    private ConfigLoader() {}

    private static class Holder {
    	
        private static final Config INSTANCE = loadConfig();
    }

    public static Config getConfig() {
    	
        return Holder.INSTANCE;
    }

    private static Config loadConfig() {
    	
        try (InputStream is = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream("application.yaml")) {

            if (is == null) {
                throw new IllegalStateException("application.yaml not found on classpath");
            }

            LoaderOptions options = new LoaderOptions();
            Yaml yaml = new Yaml(new Constructor(Config.class, options));

            Config config = yaml.load(is);

            if (config == null) {
                throw new IllegalStateException("Failed to load application.yaml");
            }

            return config;

        } catch (Exception e) {
            throw new IllegalStateException("Failed to load configuration", e);
        }
    }
}
