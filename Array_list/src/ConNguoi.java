/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author seals
 */
// Đây là Lớp (Class) ConNguoi, dùng để mô tả các đối tượng là ConNguoi
    import java.util.ArrayList;
public class ConNguoi {

//    sau đây bắt đầu mô tả các thuộc tính (property) của ConNguoi

    private String ten;
    private String quocTich;
    private String gioiTinh;
    private int tuoi;
    private boolean conSongKhong;

    // Sau đây là Khởi tạo (Constructor) -> cái này dùng để tạo các đối tượng của Lớp ConNguoi
// khởi tạo đầu tiên gọi là khởi tạo không có tham số -> tức là thằng đối tượng được tạo sẽ không có cái gì 
    public ConNguoi() {
    }

    // Khởi tạo thứ 2 gọi là khởi tạo có tham số -> tức là thằng đối tượng được tạo ra có sẵn một số thuộc tính nhất định
    public ConNguoi(String ten, String quocTich, String gioiTinh, int tuoi, boolean conSongKhong) {
        this.ten = ten;
        this.quocTich = quocTich;
        this.gioiTinh = gioiTinh;
        this.tuoi = tuoi;
        this.conSongKhong = conSongKhong;
    }

    // sau đây là getter/setter của Lớp ConNguoi -> cái này sử dụng để chỉnh sửa giá trị 
    // cho các thuộc tính của các đối tượng thuộc lớp ConNguoi
    public String getTen() {
        return ten;
    }

    // đây là hàm Setter (Thiết lập) cho thuộc tính Tên của bất cứ đối tượng ConNguoi nào
    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getQuocTich() {
        return quocTich;
    }

    public void setQuocTich(String quocTich) {
        this.quocTich = quocTich;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public boolean isConSongKhong() {
        return conSongKhong;
    }

    public void setConSongKhong(boolean conSongKhong) {
        this.conSongKhong = conSongKhong;
    }

    // Sau đây là toString() -> cái này giống như là phiếu lý lịch tư pháp số 2, 
    // sẽ cung cấp mọi thông tin nhận dạng của bất cứ đối tượng nào thuộc lớp ConNguoi
    @Override
    public String toString() {
        return "ConNguoi{" + "ten=" + ten + ", quocTich=" + quocTich + ", gioiTinh=" + gioiTinh + ", tuoi=" + tuoi + ", conSongKhong=" + conSongKhong + '}';
    }
public static void main(String[] args) {
    // Kiến thức về ArrayList,đầu tiên tôi sẽ khởi tạo 1 cái Arraylist
    ArrayList ngoctrai = new ArrayList<>();
    ArrayList ngoctrai2 = new ArrayList<Integer>();// khai bao Array voi kieu du lieu bat buoc
    ArrayList ngoctrai3 = new ArrayList<ConNguoi>();


    // tao mot object trong arraylist mang ten ngoctrai
    // them moi du lieu vao arraylist o tren
    ngoctrai.add(1);
    ngoctrai.add("Ngoc trai thay Ngoc Anh xau");
    ngoctrai.add(new ConNguoi("Duc Fuck","Viet Nam","Trai",20,false));
    ngoctrai.add(true);
    ngoctrai.add(false);
    ngoctrai.add('g');
    ngoctrai.add(4.5);
  // kiem tra phan tu tai vi tri thu 2
    System.out.println("phan tu tai vi tri thu hai la:"+ngoctrai.get(1));
    System.out.println("phan tu tai vi tri thu ba la:"+ngoctrai.get(2));
    System.out.println("phan tu tai vi tri thu tu la:"+ngoctrai.get(3));
    System.out.println("phan tu tai vi tri thu nam la:"+ngoctrai.get(4));
    System.out.println("phan tu tai vi tri thu sau la:"+ngoctrai.get(5));
    for (int i =0; i<ngoctrai.size();i++){
        System.out.println("Phan tu tai vi tri "+ i + " la "+ngoctrai.get(i));
    }
// BTVN su dung kien thuc ve ArrayList va vong lap, tao 1 ArryList
// sau do in ra theo cu phap nhung phan tu > 5 (in ra thep cu phap la phan tu nam o index 4, co gia tri la 10
}}


