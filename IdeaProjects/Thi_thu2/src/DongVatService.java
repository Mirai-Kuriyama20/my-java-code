import java.util.ArrayList;
import java.util.Scanner;

public class DongVatService {
    ArrayList<DongVat> list = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    public void Nhap(){
        System.out.println("xin moi ban nhap ma dong vat");
        String ma = scanner.nextLine();
        System.out.println("xin moi ban nhap ten dong vat");
        String ten = scanner.nextLine();
        System.out.println("xin moi ban nhap ten can nang");
        int can = Integer.parseInt(scanner.nextLine());
        System.out.println(" xin moi nhap noi song");
        String noiSong = scanner.nextLine();

        DongVat dongVat = new DongVat();
        dongVat.setMaDongVat(ma);
        dongVat.setTenDongVat(ten);
        dongVat.setCanNang(can);
        dongVat.setNoiSong(noiSong);

        list.add(dongVat);
    }
    public void Xuat(){
        for(int i=0;i<list.size();i++){
        System.out.println(list.get(i));
        }
    }
    public void Timkiem(){
        System.out.println("xin moi ban nhap can nang tim kiem:");
        int x=0;
        x =scanner.nextInt();
        while(x<0){
            System.out.println("xin moi ban nhap so duong");
            x = scanner.nextInt();
        }
        for(DongVat dongVat : list){
            if(dongVat.getCanNang()>x){
             System.out.println(dongVat);
            }

            }
        }
    }

