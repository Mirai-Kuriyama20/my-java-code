package main;

import model.Student;
import repository.StudentRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Service {
    StudentRepository repo = new StudentRepository();
    Scanner scanner = new Scanner(System.in);
    public List<Student> findall() throws SQLException {
        return repo.findAll();
    }
    public void update(Student student) throws Exception{
        repo.update(student);
    }
    public void delete(int id) throws Exception {
        repo.delete(id);
    }
    public List<Student> findByName(String name) throws Exception{
        return repo.findByName(name);
    }
}
