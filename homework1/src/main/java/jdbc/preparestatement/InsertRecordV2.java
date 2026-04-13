package jdbc.preparestatement;

import jdbc.DatabaseConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class InsertRecordV2 {
    static void main() {
        DatabaseConnectionManager dcm = new DatabaseConnectionManager("java2N_sp26_sd21301", "minh", "123456");
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        try{
            connection = dcm.getConnection();

            String sql = """
                insert into students2 (id,name,age) values (?,?,?);
                """;
            statement = connection.prepareStatement(sql);
            statement.setInt(1,1);
            statement.setString(2,"mai");
            statement.setInt(3,40);

            statement.executeUpdate();
            System.out.println("done");

        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            //close
            if(connection != null){
                try{
                    connection.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (statement != null){
                try{
                    statement.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (resultSet !=null){
                try{
                    resultSet.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

    }
}
