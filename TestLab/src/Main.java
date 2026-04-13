import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
          HocSinhService service = new HocSinhService();
        HocSinh hocSinh1 = new HocSinh();
        HocSinh hocSinh2 = new HocSinh();
        hocSinh1.setTen("hoa");
        hocSinh1.setMaSo(1);
        hocSinh1.setEmail("123.fake@gmail.com");
        hocSinh1.setSoDT("099999999");
        hocSinh1.setDiemtienganh(8);
        hocSinh1.setDiemtin(8);
        hocSinh1.setDiemtoan(8);

        hocSinh2.setTen("Trung");
        hocSinh2.setMaSo(2);
        hocSinh2.setEmail("12345.fake@gmail.com");
        hocSinh2.setSoDT("099999112");
        hocSinh2.setDiemtienganh(6);
        hocSinh2.setDiemtin(9);
        hocSinh2.setDiemtoan(10);
        System.out.println(hocSinh1.showstudent());
        System.out.println(hocSinh2.showstudent());
        hocSinh1.diemTB();
        hocSinh2.diemTB();
        System.out.println("1.add student");
        System.out.println("2.show student rank");
        System.out.println("3.change student score");
        System.out.println("4.remove student");
        System.out.println("5.exit");
        Scanner scanner = new Scanner(System.in);
        int choice =0;
        choice = scanner.nextInt();
        switch (choice){
            case 1:
                service.addStudent();
                break;
            case 2:
                service.student_rank();
                break;
            case 3:
                service.changestudentscore();
                break;
            case 4:
                service.removeStudent();
                break;
            case 5:
                System.out.println("exit the progamming");
                break;
            default:{
                System.out.println("please enter a number 1 to 5");
            }
        }
        }
    }
