public class HocSinh {
    int maSo;
    String ten;
    String email;
    String soDT;
    int diemtoan;
    int diemtin;
    int diemtienganh;
public double diemTB(){
    return (getDiemtienganh()+getDiemtin()+ getDiemtoan())/3;
}
    public String showstudent(){
        return getMaSo() +getTen() + getEmail() +getSoDT()  + getDiemtoan() + getDiemtin() + getDiemtienganh();
    }
    public HocSinh() {
    }

    public HocSinh(int maSo, String ten, String email, String soDT, int diemtoan, int diemtin, int diemtienganh) {
        this.maSo = maSo;
        this.ten = ten;
        this.email = email;
        this.soDT = soDT;
        this.diemtoan = diemtoan;
        this.diemtin = diemtin;
        this.diemtienganh = diemtienganh;
    }

    public int getMaSo() {
        return maSo;
    }

    public void setMaSo(int maSo) {
        this.maSo = maSo;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSoDT() {
        return soDT;
    }

    public void setSoDT(String soDT) {
        this.soDT = soDT;
    }

    public int getDiemtoan() {
        return diemtoan;
    }

    public void setDiemtoan(int diemtoan) {
        this.diemtoan = diemtoan;
    }

    public int getDiemtin() {
        return diemtin;
    }

    public void setDiemtin(int diemtin) {
        this.diemtin = diemtin;
    }

    public int getDiemtienganh() {
        return diemtienganh;
    }

    public void setDiemtienganh(int diemtienganh) {
        this.diemtienganh = diemtienganh;
    }

    @Override
    public String toString() {
        return "HocSinh{" +
                "maSo=" + maSo +
                ", ten='" + ten + '\'' +
                ", email='" + email + '\'' +
                ", soDT='" + soDT + '\'' +
                ", diemtoan=" + diemtoan +
                ", diemtin=" + diemtin +
                ", diemtienganh=" + diemtienganh +
                '}';
    }
}
