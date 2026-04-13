import java.util.ArrayList;
import java.util.Scanner;

public class DongVatService {
    ArrayList<DongVat> list = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    public void nhap(){
        System.out.println("please enter the code:");
        String code = scanner.nextLine();
        System.out.println("please eneter the name:");
        String name = scanner.nextLine();
        System.out.println("please enter the weight:");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.println("please enter the living");
        String living = scanner.nextLine();

        DongVat dongVat = new DongVat();
        dongVat.setMaDongVat(code);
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
        int x =0;
        System.out.println("please enter you weight");
        x = Integer.parseInt(scanner.nextLine());
        while(x<0){
            System.out.println("please enter the postive number");
            x = Integer.parseInt(scanner.nextLine());
        }
        System.out.println("the animal have more than weight"+x+":");
        for(DongVat dongVat :list){
            if(x<dongVat.getCanNang()){
                System.out.println(dongVat);
            }
            else{
                System.out.println("no animal have more than"+x+":");
            }

        }
    }
}
