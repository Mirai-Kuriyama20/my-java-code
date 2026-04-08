import java.util.ArrayList;
import java.util.Scanner;

public class HocSinhService {
    ArrayList<HocSinh> list = new ArrayList<>();
 Scanner scanner = new Scanner(System.in);
    public void student_rank(){
        for(int i=0;i< list.size();i++){
            HocSinh hocSinh = list.get(i);
            if(hocSinh.diemTB()>=8 && hocSinh.diemTB()<=10){
                System.out.println("Gioi " + hocSinh.getMaSo()+ hocSinh.getTen() + hocSinh.getSoDT()
                + hocSinh.diemTB());
            }
            else if(hocSinh.diemTB()>=6 && hocSinh.diemTB()<8){
                System.out.println("kha "+ hocSinh.getMaSo()+ hocSinh.getTen() + hocSinh.getSoDT()
                        + hocSinh.diemTB());
            }
            else {
                System.out.println("TB "+ hocSinh.getMaSo()+ hocSinh.getTen() + hocSinh.getSoDT()
                        + hocSinh.diemTB());
            }
        }
    }
    public void changestudentscore(){
        System.out.println("please enter the student id:");
        int maSo =0;
        maSo = scanner.nextInt();
        for(int i = 1;i< list.size();i++){
            if(maSo== list.get(i).maSo){
                System.out.println(" new diemtoan");
                int toan = scanner.nextInt();
                scanner.nextLine();
                System.out.println(" new diemtin");
                int tin = scanner.nextInt();
                scanner.nextLine();
                System.out.println(" new diemtienganh");
                int tienganh = scanner.nextInt();
                scanner.nextLine();
                list.get(i).setDiemtoan(toan);
                list.get(i).setDiemtin(tin);
                list.get(i).setDiemtienganh(tienganh);
                break;
            }

        }

        }
   public void removeStudent(){
       System.out.println("please enter the id to remove a student");
       int maSo =0;
       maSo = scanner.nextInt();
       for(int i = 1;i< list.size();i++){
           if(maSo== list.get(i).maSo){
               list.remove(i);
               break;
           }
       }
   }
   public void addStudent(){
       System.out.println("add maso");
       int maso = scanner.nextInt();
       scanner.nextLine();
       System.out.println("add ten");
       String ten = scanner.nextLine();
       scanner.nextLine();
       System.out.println("add email");
       String email = scanner.nextLine();
       scanner.nextLine();
       System.out.println("add soDT");
       String soDT = scanner.nextLine();
       scanner.nextLine();
       System.out.println("add diemtoan");
       int diemtoan = scanner.nextInt();
       scanner.nextLine();
       System.out.println("add diemtin");
       int diemtin = scanner.nextInt();
       scanner.nextLine();
       System.out.println("add diemtienganh");
       int diemtienganh = scanner.nextInt();
       scanner.nextLine();
       HocSinh hocSinh = new HocSinh();
       hocSinh.setMaSo(maso);
       hocSinh.setTen(ten);
       hocSinh.setEmail(email);
       hocSinh.setSoDT(soDT);
       hocSinh.setDiemtoan(diemtoan);
       hocSinh.setDiemtin(diemtin);
       hocSinh.setDiemtienganh(diemtienganh);
       list.add(hocSinh);
   }
    }
