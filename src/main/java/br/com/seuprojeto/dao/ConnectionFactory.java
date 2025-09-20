package br.com.seuprojeto.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;

public class ConnectionFactory {

    public static Connection getConnection() throws SQLException {
        try (InputStream is = ConnectionFactory.class.getResourceAsStream("/application.properties")) {
            Properties props = new Properties();
            props.load(is);
            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String pass = props.getProperty("db.password");
            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            throw new SQLException("Erro ao carregar propriedades do DB: " + e.getMessage(), e);
        }
    }
}
