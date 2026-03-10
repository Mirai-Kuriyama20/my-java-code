import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
          PhimService service = new PhimService();
          int luachon = 0;
        do{
            System.out.println("1.Nhap thong tin doi tuong");
            System.out.println("2.Hien thi danh sach doi tuong");
            System.out.println("3. tim kiem thoi gian phim");
            System.out.println("4.thoat");
            try{
             luachon = Integer.parseInt(scanner.nextLine());
            switch(luachon){
                case 1:{
                    service.nhap();
                    break;
                }
                case 2:{
                    service.xuat();
                    break;
                }
                case 3:{
                    service.timkiem();
                    break;
                }
                case 4:{
                    System.out.println("thoat chuong trinh");
                    break;
                }
                default:{
                    System.out.println("Xin moi ban nhap lai: ");
                }
            }
            }catch(Exception e){
                System.out.println("xin moi nhap so");
            }


        }while(luachon!=4);


              }
          }
