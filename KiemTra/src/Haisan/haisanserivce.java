package Haisan;

import java.util.ArrayList;
import java.util.Scanner;

public class haisanserivce {
 ArrayList<Haisan> list = new ArrayList<>();
 Scanner scanner = new Scanner(System.in);
 public void nhap(){
     int luachon =0;
     do{
     System.out.println("moi nhan ban nhap ma");
     String ma = scanner.nextLine();
     System.out.println("moi nhap ten hai sai");
     String ten = scanner.nextLine();
     System.out.println("moi nhap chieu cao:");
     int chieucao = scanner.nextInt();
     scanner.nextLine();
     System.out.println("con tuoi khong?");
     String tuoi = scanner.nextLine();
     boolean isTuoi = tuoi.compareToIgnoreCase("co") ==0? true:false;
     Haisan haisan = new Haisan(ma,ten,chieucao,isTuoi);
     list.add(haisan);
     System.out.println("ban co muon nhap lai khong ?");
     String nhaplai = scanner.nextLine();
  luachon = (nhaplai.compareToIgnoreCase("co")==0)? 1:0;}while(luachon!=0);
public void xuat(){
     for(int i=0;i<list.size();i++){
         System.out.println(list.get(i));
     }
     }



 }
}
