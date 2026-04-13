import java.util.ArrayList;
import java.util.Scanner;

public class DongVatService {
  ArrayList<Dong_vat> list = new ArrayList<>();
  Scanner scanner = new Scanner(System.in);
  public void nhap(){
    System.out.println("xin may nhap ma:");
    String ma = scanner.nextLine();
    System.out.println("xin may nhap ten:");
    String ten = scanner.nextLine();
    System.out.println("xin moi nhap so can:");
    int so = Integer.parseInt(scanner.nextLine());
    System.out.println("xin may nhap noi Song:");
    String noi_song = scanner.nextLine();

    Dong_vat dongVat = new Dong_vat();
    dongVat.setMaDongVat(ma);
    dongVat.setTenDongVat(ten);
    dongVat.setCanNang(so);
    dongVat.setNoiSong(noi_song);

     list.add(dongVat);



  }
  public void xuat(){
    for(int i=0; i<list.size();i++){
      System.out.println(list.get(i));
    }
  }
  public void timkiem(){
    int x=0;
    System.out.println("xin moi nhap can nang");
    x = scanner.nextInt();

    while(x<0){
      System.out.println("xin moi ban so duong:");
      x= scanner.nextInt();
    }
   System.out.println("so can nang lon hon"+ x+":");
   for(Dong_vat cannang : list){
     if(cannang.getCanNang()>x){
       System.out.println(cannang);
     }
     else{
       System.out.println("khong co dong vat nao nang"+x+":");
     }
   }
  }
}
