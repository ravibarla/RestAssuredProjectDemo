package utils;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

public final class MySqlUtils {

    private static final Properties MYSQL_PROPERTIES = loadMySqlProperties();

    private MySqlUtils() {
    }

    private static Properties loadMySqlProperties() {
        try (InputStream inputStream = MySqlUtils.class.getClassLoader()
                .getResourceAsStream("mysql/mysql.properties")) {
            if (inputStream == null) {
                throw new RuntimeException("mysql/mysql.properties not found in classpath");
            }
            Properties properties = new Properties();
            properties.load(inputStream);
            return properties;
        } catch (Exception e) {
            throw new RuntimeException("Unable to load MySQL properties", e);
        }
    }

    public static String getExpectedValueFromDb(String placeId) {
        String url = MYSQL_PROPERTIES.getProperty("mysql.url");
        String username = MYSQL_PROPERTIES.getProperty("mysql.username");
        String password = MYSQL_PROPERTIES.getProperty("mysql.password");
        String table = MYSQL_PROPERTIES.getProperty("mysql.table");
        String idColumn = MYSQL_PROPERTIES.getProperty("mysql.idColumn");
        String validationColumn = MYSQL_PROPERTIES.getProperty("mysql.validationColumn");

        String sql = "SELECT " + validationColumn + " FROM " + table + " WHERE " + idColumn + " = ?";

        try {
            Class.forName(MYSQL_PROPERTIES.getProperty("mysql.driver"));
            try (Connection connection = DriverManager.getConnection(url, username, password);
                    PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, placeId);
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        return resultSet.getString(validationColumn);
                    }
                }
            }
            throw new RuntimeException("No DB row found for place id: " + placeId);
        } catch (Exception e) {
            throw new RuntimeException("Failed to validate response with MySQL", e);
        }
    }
}
