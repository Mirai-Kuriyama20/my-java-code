package jdbc.preparestatement;

import jdbc.DatabaseConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class updateV2 {
    static void main() {

        DatabaseConnectionManager dcm = new DatabaseConnectionManager("java2N_sp26_sd21301", "minh", "123456");
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        try{
            connection = dcm.getConnection();

            String sql = """
                   Update students2
                   Set name=?,age=?
                   where id=?;
                """;
            statement = connection.prepareStatement(sql);
            statement.setString(1,"nghia");
            statement.setInt(2,40);
            statement.setInt(3,1);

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
