package main;

import util.DatabaseConnectionManager;
import util.JdbcMain;
import java.sql.Connection;
import java.sql.SQLException;

public class main{
    public static void main(String[] args) {
        DatabaseConnectionManager dcm = new DatabaseConnectionManager("java2N_sp26_sd21301", "minh", "123456");

        try (Connection connection = dcm.getConnection()) {

            System.out.println("Connected...");

        } catch (SQLException e) {
            System.out.println("Failed to connect to database");
            e.printStackTrace();
        }
    }
}