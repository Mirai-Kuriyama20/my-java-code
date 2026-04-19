package main;

import model.Student;
import repository.StudentRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Method {
    StudentRepository repository = new StudentRepository();
    Scanner scanner = new Scanner(System.in);
    public void menu(){
        System.out.println("1.FindAll");
        System.out.println("2.update by id");
        System.out.println("3.delete by id");
        System.out.println("4.find by name");
        System.out.println("5.prices");
        System.out.println("6.exit");
    }
    public void findAll() throws SQLException {
        repository.findall().forEach(student -> System.out.println(student));
    }
    public void updateById() throws SQLException{
        System.out.println("please enter the id ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("please enter the name");
        String name = scanner.nextLine();
        System.out.println("pleasee enter the age");
        int age = scanner.nextInt();
        scanner.nextLine();
        repository.update(new Student(id,name,age));
        System.out.println("done");
        repository.findall().forEach(student -> System.out.println(student));
    }
    public void deleteById() throws SQLException{
        System.out.println("please enter the id");
        int id = scanner.nextInt();
        scanner.nextLine();
        repository.delete(id);
        System.out.println("done");
        repository.findall().forEach(student -> System.out.println(student));
    }
    public void findByName() throws SQLException{
        scanner.nextLine();
        System.out.println("please enter the name");
        String name = scanner.nextLine();
        List<Student> students = repository.findByName(name);
        if(!students.isEmpty()){
            System.out.println(students);
        }
        else{
            System.out.println("they have no student");
        }
    }
    public void price(){
        System.out.println("please enter the price");
        int price =0;
        price = scanner.nextInt();
        scanner.nextLine();
        while(!(price>=0&&price<=10)){
            System.out.println("please enter the price 1 to 10");
            price = scanner.nextInt();
        }
        System.out.println("the price is:"+repository.price(price));
    }
}
