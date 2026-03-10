package abc;

public class Student {

    protected int abc;

    // int
    private int add(int a, int b) {
        System.out.println("int add");
        return a + b;
    }

    // double
    protected double add(double a, double b) {
        System.out.println("double add");
        return a + b;
    }
    // string
    public String add(String a, String b) {
        System.out.println("String add");
        return a + b;
    }
}