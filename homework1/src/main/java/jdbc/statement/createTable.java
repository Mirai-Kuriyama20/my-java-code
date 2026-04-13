package jdbc.statement;

import jdbc.DatabaseConnectionManager;

import java.sql.*;

public class createTable {
     static void main() {
        DatabaseConnectionManager dcm = new DatabaseConnectionManager("java2N_sp26_sd21301", "minh", "123456");
         Connection connection = null;
         Statement statement = null;
         ResultSet resultSet = null;

         try{
        connection = dcm.getConnection();
        statement = connection.createStatement();
        String sql = """
                create table students2(
                id int not null,
                name Nvarchar(30) not null,
                age int not null
                );
                """;
        statement.execute(sql);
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
