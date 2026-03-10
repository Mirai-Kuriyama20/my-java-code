package Test;

import java.lang.reflect.Array;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Scanner;

public class MayBayserivce {
    ArrayList<MayBay> list =new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    public void nhap(){
        System.out.println("nhap ten");
        String ten =scanner.nextLine();
        System.out.println("nhap so ghe");
        int ghe = scanner.nextInt();
        System.out.println("co bay duoc khong ");
        String Conbayduockhong = scanner.nextLine();
        MayBay doituong = new MayBay();
        doituong.setTen(ten);
        doituong.setGhe(ghe);
        doituong.setConbayduockhong(Conbayduockhong.equalsIgnoreCase("co"));
        list.add(doituong);
    }
    public void xuat(){
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }
    }
    public void timkiem(){

    }
}
