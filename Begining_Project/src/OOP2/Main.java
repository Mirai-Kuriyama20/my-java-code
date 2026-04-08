package OOP2;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Studentservice studentservice = new Studentservice();
        Students students1 = new Students(1, "Khanh", "PH111111", 9, 9, 9);
        Students students2 = new Students(2, "Trang", "PH777777", 8, 8, 8);
        Students students3 = new Students(3, "Nghia", "PH333333", 3, 3, 3);
        Students students4 = new Students(4,"Dat","PH444444",7,7,7);
        Students students5 = new Students(5,"Hoa","ph555555",5,5,5);
        ArrayList<Students> list = new ArrayList<>();
        list.add(students1);
        list.add(students2);
        list.add(students3);
        list.add(students4);
        list.add(students5);

//      for(int i=0;i< list.size();i++){
//          System.out.println(list.get(i));
//      }
        System.out.println("diem trung binh cua moi ban la:");
        System.out.println(students1.diemTB()+" " +students1.name);
        System.out.println(students2.diemTB()+" " +students2.name);
        System.out.println(students3.diemTB()+" " +students3.name);
        System.out.println(students4.diemTB()+" " +students4.name);
        System.out.println(students5.diemTB()+" " +students5.name);
 for(int i=0;i< list.size();i++){
     Students students = list.get(i);
     if(students.diemTB()>=8 && students.diemTB()<=10){
         System.out.println("Gioi " + students.getName());
     }
     else if(students.diemTB()>=6 && students.diemTB()<8){
         System.out.println("kha "+students.getName());
     }
     else {
         System.out.println("TB "+students.getName());
     }
 }

//        studentservice.addStudent();
//        studentservice.removeStudent();
//        studentservice.changestudent();
          studentservice.showStudent();



  }
   }

