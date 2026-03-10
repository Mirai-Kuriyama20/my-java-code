package sd21301_arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class maybayservice {
    ArrayList<mayBay> list = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    public void nhap(){
    System.out.println("moi ban nhap ten:");
    String ten = scanner.nextLine();
    System.out.println("moi ban nhap so ghe:");
    int ghe = scanner.nextInt();
    scanner.nextLine();
    System.out.println("co bay duoc khong:");
    String cobayduockhong = scanner.nextLine();
    mayBay doituong = new mayBay();
    doituong.setTen(ten);
    doituong.setGhe(ghe);
    doituong.setCoBayDuocKhong(cobayduockhong.equalsIgnoreCase("co"));
     list.add(doituong);
    }
    public void xuat(){
     for(int i=0;i< list.size();i++){
      System.out.println(list.get(i));
     }
    }
    public void timkiem(){
     System.out.println("moi ban tim kiem");
     String timkiem = scanner.nextLine();
     System.out.println("cai ban tim la:"+timkiem);
    }
}