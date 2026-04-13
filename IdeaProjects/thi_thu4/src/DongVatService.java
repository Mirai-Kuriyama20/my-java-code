import java.util.ArrayList;
import java.util.Scanner;

public class DongVatService {
    ArrayList<DongVat> list = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    public void nhap(){
        System.out.println("please enter your code");
        String code = scanner.nextLine();
        System.out.println("please enter your animal name");
        String name = scanner.nextLine();
        System.out.println("please enter you weight");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.println("please eneter your living");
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
        System.out.println("please enter your weight");
        x = Integer.parseInt(scanner.nextLine());
        while(x<0){
            System.out.println("please enter postive number");
            x = Integer.parseInt(scanner.nextLine());
        }
        System.out.println("the animal have "+x+"more weight");
        for(DongVat dongVat : list){
            if(dongVat.getCanNang()>x){
                System.out.println(dongVat);
            }
            else{
                System.out.println("no animal have"+x+"weight");
            }
        }
    }
}
