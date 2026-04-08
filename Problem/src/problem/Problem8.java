package problem;

public class Problem8 {
    public void palindrome(String name) {
        String letter = "";
        for (int i = name.length() - 1; i >= 0; i--) {
            char letter1 = name.charAt(i);
            letter += letter1;
        }
        System.out.println(letter);
        System.out.println(letter.equals(name));
    }
}
