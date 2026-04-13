package Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentService {
   private List<Student> students = new ArrayList<>();

   public void addStudent(Student student){
       students.add(student);
   }
   public List<Student> getAllStudent(){
       return students;
   }
   public Student findStudentBynid(int id){
    for(Student student : students){
        if(student.getId() ==id){
            return student;
        }
    }
       return null;
   }
//   public Boolean removeStudent(int id){
//       if(id==students.getId()){
//           removeStudent(id);
//           students.remove();
//           return true;
//       }
//       return false;
//   }

// public List<Student> students = new ArrayList<>();
//    Scanner scanner = new Scanner(System.in);
// public void addStudent(){
//     System.out.println("please enter the name:");
//     String name = scanner.nextLine();
//     System.out.println("please enter your age:");
//    }
}
