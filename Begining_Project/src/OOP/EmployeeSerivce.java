package OOP;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeSerivce {
    ArrayList<Employee> employees = new ArrayList<>();
 public void insert(){
     Scanner scanner = new Scanner(System.in);
     System.out.println("please enter the Employee name:");
     String name = scanner.nextLine();
     System.out.println("please enter the Employee email:");
     String email = scanner.nextLine();
     System.out.println("please enter the Employee phone:");
     int phone = scanner.nextInt();
     System.out.println("pleae enter Employee salary ");
     double salary = scanner.nextDouble();
     Employee employee = new Employee();
     employee.setName(name);
     employee.setEmail(email);
     employee.setPhone(phone);
     employee.setSalary(salary);
     employees.add(employee);
 }
 public void show(){
     for(Employee employee :employees){
         System.out.println(employee);
     }
 }
}
