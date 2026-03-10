package Test;

public class MayBay {
    private String ten;
    private int ghe;
    private boolean conbayduockhong;

    public MayBay() {
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getGhe() {
        return ghe;
    }

    public void setGhe(int ghe) {
        this.ghe = ghe;
    }

    public boolean isConbayduockhong() {
        return conbayduockhong;
    }

    public void setConbayduockhong(boolean conbayduockhong) {
        this.conbayduockhong = conbayduockhong;
    }

    @Override
    public String toString() {
        return "MayBay{" +
                "ten='" + ten + '\'' +
                ", ghe=" + ghe +
                ", conbayduockhong=" + conbayduockhong +
                '}';
    }
}
