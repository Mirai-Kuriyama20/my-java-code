package main;

import model.Student;
import repository.StudentRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Controller {
   static void main() throws Exception {
        Method method = new Method();
        Scanner scanner = new Scanner(System.in);
        while(true){
            method.menu();
            int choice = scanner.nextInt();
            switch (choice){
                case 1-> method.findAll();
                case 2 -> method.updateById();
                case 3 -> method.deleteById();
                case 4 -> method.findByName();
                case 5 -> method.price();
                case 6-> {return;}
            }
            }
        }
    }

