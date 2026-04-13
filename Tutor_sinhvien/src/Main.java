import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main_SinhVien {

    public static RepoSinhVien repo = new RepoSinhVien();
    public static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<SinhVien> listSV= repo.getAll();
        System.out.println("ds sv : ");
        for(SinhVien x: listSV){
            System.out.println(x);
        }

    }

}