package repository;

import model.Student;
import util.DatabaseConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class StudentRepository {
    String find_All_Sql = "select * from students2";
    String update_SQl = "update students2 set name=?,age=? where id=?";
    String delete_SQl = "delete from students2 where id=?";
    String find_By_Name_Sql ="select * from students2 where name like ?";
    DatabaseConnectionManager dcm = new DatabaseConnectionManager("java2N_sp26_sd21301", "minh", "123456");
    public List<Student> findall() throws SQLException {
        List<Student> student = new ArrayList<>();
    Connection connection = null;
    Statement statement = null;
    ResultSet resultSet = null;
try{
        connection = dcm.getConnection();
        statement = connection.createStatement();

        resultSet = statement.executeQuery(find_All_Sql);
        while(resultSet.next()){
            student.add(new Student(resultSet.getInt("id"),resultSet.getString("name"), resultSet.getInt("age")));
        }
        return student;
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
return null;
}
    public void update(Student student) throws SQLException{
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try {

            connection = dcm.getConnection();


            statement = connection.prepareStatement(update_SQl);

            statement.setString(1,student.getName());
            statement.setInt(2, student.getAge());
            statement.setInt(3, student.getId());

            statement.executeUpdate();


        } catch (Exception e) {

            e.printStackTrace();
        } finally {

            // close
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            if (statement != null) {
                try {
                    statement.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
}
    }
    public void delete( int id){
    Connection connection = null;
    PreparedStatement statement = null;
    ResultSet resultSet = null;
        try{
        connection = dcm.getConnection();

        statement = connection.prepareStatement(delete_SQl);
        statement.setInt(1,id);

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
    public List<Student> findByName(String name) throws SQLException{
        List<Student> students = new ArrayList<>();
        try (Connection connection = dcm.getConnection();
             PreparedStatement statement = connection.prepareStatement(find_By_Name_Sql)) {
            statement.setString(1, "%" + name + "%");

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    students.add(new Student(
                            resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getInt("age")
                    ));
                }
            }
        }
        return students;
    }
public boolean price(int price){
        if(price>=5){
            return true;
        }
        return false;
}
}//close

