package repository;

import model.Student;
import util.DatabaseConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
    DatabaseConnectionManager dcm = new DatabaseConnectionManager("java2N_sp26_sd21301","minh","123456");
    String find_All_Sql ="select * from students";
    String update_Sql ="update students set name=?,age=? where id=?";
    String delete_Sql ="delete from students where id=?";
    String find_By_Name_Sql="select * from students where name like ?";
    public List<Student> findAll() throws SQLException {
        List<Student> students = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        try{
            connection =dcm.getConnection();
            statement= connection.createStatement();
            resultSet = statement.executeQuery(find_All_Sql);
            while(resultSet.next()){
                students.add(new Student(resultSet.getInt("id"),resultSet.getString("name"), resultSet.getInt("age")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            if(connection != null){
                try{
                connection.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(statement != null){
                try{
                    statement.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if (resultSet !=null){
                try{
                    resultSet.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            }
    return students;}
    public void update(Student student) throws SQLException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try{
            connection = dcm.getConnection();
            preparedStatement = connection.prepareStatement(update_Sql);
            preparedStatement.setString(1,student.getName());
            preparedStatement.setInt(2,student.getAge());
            preparedStatement.setInt(3,student.getId());

            preparedStatement.executeUpdate();

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(connection !=null){
                try{
                    connection.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if(preparedStatement !=null){
                try{
                    preparedStatement.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(resultSet !=null){
                try{
                    resultSet.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }
    public void delete(int id) throws Exception{
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {

            connection = dcm.getConnection();
            preparedStatement =connection.prepareStatement(delete_Sql);
            preparedStatement.setInt(1,id);

            preparedStatement.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(connection != null){
                try{
                    connection.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(preparedStatement !=null){
                try{
                    preparedStatement.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(resultSet !=null){
                try{
                    resultSet.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }
    public List<Student> findByName(String name) throws Exception{
        List<Student> students = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try{
            connection = dcm.getConnection();
            preparedStatement= connection.prepareStatement(find_By_Name_Sql);
            preparedStatement.setString(1,"%"+name+"%");
            resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                students.add(new Student(resultSet.getInt("id"),resultSet.getString("name"), resultSet.getInt("age")));
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
        if(connection != null){
            try{
                connection.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        if(preparedStatement !=null){
            try{
                preparedStatement.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        if(resultSet != null){
            try{
                resultSet.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        }
    return students;}
}
