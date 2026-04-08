package OOP2;

public class Students {
   public int id;
   public String name;
   public String code;
    public int C;
    public  int Java1;
    public   int English;


    public  double diemTB(){
    return (C +Java1 + English)/3;
}
    public Students() {
    }

    public Students(int id, String name, String code, int c, int java1, int english) {
        this.id = id;
        this.name = name;
        this.code = code;
        C = c;
        Java1 = java1;
        English = english;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getC() {
        return C;
    }

    public void setC(int c) {
        C = c;
    }

    public int getJava1() {
        return Java1;
    }

    public void setJava1(int java1) {
        Java1 = java1;
    }

    public int getEnglish() {
        return English;
    }

    public void setEnglish(int english) {
        English = english;
    }

    @Override
    public String toString() {
        return "{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", C=" + C +
                ", Java1=" + Java1 +
                ", English=" + English +
                '}';
    }
}
