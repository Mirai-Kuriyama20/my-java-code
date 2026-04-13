package jdbc.statement;
import jdbc.DatabaseConnectionManager;
import jdbc.model.Student;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class selectAll {
    static void main()
        {
            DatabaseConnectionManager dcm = new DatabaseConnectionManager("java2N_sp26_sd21301", "minh", "123456");
            Connection connection = null;
            Statement statement = null;
            ResultSet resultSet = null;

            try{
                connection = dcm.getConnection();
                statement = connection.createStatement();
                String sql = """
                select id,name,age from students2;
                """;
                resultSet = statement.executeQuery(sql);
                while(resultSet.next()){
                   int id = resultSet.getInt("id");
                   String name = resultSet.getString("name");
                   int age = resultSet.getInt("age");
                    Student student = new Student(id,name,age);
                    System.out.println(student);
                }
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

