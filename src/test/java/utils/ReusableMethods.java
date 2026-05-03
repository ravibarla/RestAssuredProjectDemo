package utils;

import java.io.InputStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public final class ReusableMethods {
    private static final Properties GLOBAL_PROPERTIES = loadGlobalProperties();

    private ReusableMethods() {
    }

    private static Properties loadGlobalProperties() {
        try (InputStream inputStream = ReusableMethods.class.getClassLoader()
                .getResourceAsStream("global.properties")) {
            if (inputStream == null) {
                throw new RuntimeException("global.properties not found in classpath");
            }
            Properties properties = new Properties();
            properties.load(inputStream);
            return properties;
        } catch (Exception e) {
            throw new RuntimeException("Unable to load global.properties", e);
        }
    }

    public static RequestSpecification getLoginRequestSpecification() {
        String baseUrl = GLOBAL_PROPERTIES.getProperty("loginBaseUrl");
        String merchantCode = GLOBAL_PROPERTIES.getProperty("merchantCode");
        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType("application/json")
                .addHeader("merchantCode", merchantCode)
                .build();
    }
}
