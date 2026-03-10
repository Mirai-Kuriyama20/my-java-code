import java.util.ArrayList;
import java.util.Scanner;

public class DongVatSerivce {
    ArrayList<DongVat> list = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    public void nhap(){
        System.out.println("please eneter your animal code:");
        String code = scanner.nextLine();
        System.out.println("please enter your animal name:");
        String name = scanner.nextLine();
        System.out.println("please enter the animal weight:");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.println("please enter the animal living:");
        String living = scanner.nextLine();
        DongVat dongVat = new DongVat();
        dongVat.setMaDongvat(code);
        dongVat.setTenDongVat(name);
        dongVat.setCanNang(weight);
        dongVat.setNoiSong(living);

        list.add(dongVat);

    }
    public void xuat(){
        for(int i=0;i< list.size();i++){
            System.out.println(list.get(i));
        }
    }
    public void timkiem(){
        System.out.println("please enter the weight");
        int x=0;
        x = Integer.parseInt(scanner.nextLine());
        while(x<0){
            System.out.println("please eneter the positive number:");
            x = Integer.parseInt(scanner.nextLine());
        }
        for(DongVat dongVat : list){
            if(dongVat.getCanNang()>x){
                System.out.println(dongVat);
            }
            else{
                System.out.println("they no have any animal more than:"+x+"kg");
            }
        }
    }
}