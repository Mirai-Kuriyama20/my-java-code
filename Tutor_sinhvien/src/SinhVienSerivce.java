
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import model.SinhVien;
import util.DBConnect;


/**
 *
 * @author trang fpt
 */
public class RepoSinhVien {// bep nau-> chuc nang
    private Connection con=null;// bien ket noi sql
    private PreparedStatement ps=null;// xem slide 6
    private ResultSet rs=null;// tap ket qua
    private String sql=null;
    // select, insert, update, delete.

    public RepoSinhVien() {
        con=DBConnect.getConnection();
    }
    // vo cung quan trong -> load toan bo du lieu
    public ArrayList<SinhVien>  getAll(){
        sql="select id,ho_ten,ngay_sinh,dia_chi from sinh_vien";
        ArrayList listSV= new ArrayList();
        try {
            ps=con.prepareStatement(sql);
            rs=ps.executeQuery();// select
            while(rs.next()){
                int id;
                String ten, dc;
                LocalDate ns;
                id=rs.getInt(1);
                //id=rs.getInt("id");
                ten=rs.getString(2);
                dc=rs.getString(4);
                ns=LocalDate.parse(rs.getString(3));
                listSV.add(new SinhVien(id, ten, ns, dc));
            }// close while
            return listSV;
        } catch (Exception e) {// k lay dl
            System.out.println("k lay duoc dl tu sql");
            return null;
        }
    }
}
