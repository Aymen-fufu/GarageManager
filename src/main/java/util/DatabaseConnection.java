package util;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnection {

    private static final String URL = "jdbc:sqlite:identifier.sqlite";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL);
    }

    public static void main(String[] args) {

        try (Connection conn = getConnection()) {
            System.out.println(
                    "Connexion SQL reussie"
            );
        } catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

}
