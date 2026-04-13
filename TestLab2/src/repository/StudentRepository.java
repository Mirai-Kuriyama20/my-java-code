package repository;

import Entity.Student;
import util.DatabaseConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
    DatabaseConnectionManager dcm = new DatabaseConnectionManager("java2N_sp26_sd21301", "minh", "123456");
    String find_All_Sql = "select * from students2";
    String find_By_Id_Sql = "select * from students2 where id=?";
    String create_Sql = "insert into students2(id,name,age) values(?,?,?)";
    String update_Sql = "update students2 set name=?,age=? where id=? ";
    String delete_Sql = "delete from students2 where id=?";

    //1.
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            connection = dcm.getConnection();
            statement = connection.createStatement();

            resultSet = statement.executeQuery(find_All_Sql);
            while (resultSet.next()) {
                students.add(new Student(resultSet.getInt("id"), resultSet.getString("name"), resultSet.getInt("age")));
            }
            return students;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //close
            if (connection != null) {
                try {
                    connection.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (statement != null) {
                try {
                    statement.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }
//3
 public void  create(Student student) throws Exception{
     Connection connection = null;
     PreparedStatement statement = null;
     ResultSet resultSet = null;
     try{
         connection = dcm.getConnection();

         statement = connection.prepareStatement(create_Sql);
         statement.setInt(1,student.getId());
         statement.setString(2,student.getName());
         statement.setInt(3,student.getAge());

         statement.executeUpdate();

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
 //4
    public void update(Student student) throws Exception{
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        try{
            connection = dcm.getConnection();
            statement = connection.prepareStatement(update_Sql);
            statement.setString(1,student.getName());
            statement.setInt(2,student.getAge());
            statement.setInt(3,student.getId());

            statement.executeUpdate();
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
