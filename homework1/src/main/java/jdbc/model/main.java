package jdbc.model;

import jdbc.DatabaseConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class main {
    static void main() throws SQLException {
        DatabaseConnectionManager dcm = new DatabaseConnectionManager("java2N_sp26_sd21301", "minh", "123456");
        Connection connection = null;
         connection = dcm.getConnection();
        insertuse(connection,11,"cuba",999);
    }
//    static void insertuse(Connection connection,int id ,String name,int age){
//        String sql ="insert into students2(id,name,age) values(?,?,?)";
//        try(PreparedStatement ps=  connection.prepareStatement(sql)){
//        ps.setInt(1,id);
//        ps.setString(2,name);
//        ps.setInt(3,age);
//        }
static void insertuse(Connection connection, int id, String name, int age) {
    String sql = "insert into students2(id,name,age) values(?,?,?)";

    try (PreparedStatement ps = connection.prepareStatement(sql)) {

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, age);

        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
    }
}


