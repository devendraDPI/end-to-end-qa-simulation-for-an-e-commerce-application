package com.toolshop.framework.utils;

import java.io.InputStream;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

public class ConfigUtil {
    private static JsonNode config;
    private static String fileName = "config.json";

    public static JsonNode getConfig() {
        if (config == null) {
            try {
                ObjectMapper mapper = new ObjectMapper();
                InputStream is = ConfigUtil.class
                        .getClassLoader()
                        .getResourceAsStream(fileName);
                if (is == null) {
                    throw new RuntimeException(fileName + "file not found");
                }
                config = mapper.readTree(is);
            } catch (Exception e) {
                throw new RuntimeException("Failed to load" + fileName, e);
            }
        }
        return config;
    }
}
