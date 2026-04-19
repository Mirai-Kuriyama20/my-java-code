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

    // 1. Find All
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        try (Connection connection = dcm.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(find_All_Sql)) {

            while (resultSet.next()) {
                students.add(new Student(resultSet.getInt("id"), resultSet.getString("name"), resultSet.getInt("age")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return students;
    }

    // 3. Create
    public void create(Student student) throws Exception {
        try (Connection connection = dcm.getConnection();
             PreparedStatement statement = connection.prepareStatement(create_Sql)) {

            statement.setInt(1, student.getId());
            statement.setString(2, student.getName());
            statement.setInt(3, student.getAge());

            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    // 4. Update
    public void update(Student student) throws Exception {
        try (Connection connection = dcm.getConnection();
             PreparedStatement statement = connection.prepareStatement(update_Sql)) {

            statement.setString(1, student.getName());
            statement.setInt(2, student.getAge());
            statement.setInt(3, student.getId());

            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    // Find By Id
    public List<Student> findById(int id) {
        List<Student> students = new ArrayList<>();
        try (Connection connection = dcm.getConnection();
             PreparedStatement statement = connection.prepareStatement(find_By_Id_Sql)) {

            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    students.add(new Student(resultSet.getInt("id"), resultSet.getString("name"), resultSet.getInt("age")));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return students;
    }

    // Delete
    public void delete(int id) {
        try (Connection connection = dcm.getConnection();
             PreparedStatement statement = connection.prepareStatement(delete_Sql)) {

            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
