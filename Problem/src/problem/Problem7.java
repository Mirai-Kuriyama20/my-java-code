package problem;

public class Problem7 {
    public void stringNumberSum(){
        String number ="567890";
        int number2 = 0;
        String[] letter = number.split("");
        for(int i=0;i< letter.length;i++){
            // 5 6 7 8 9 0
            number2+=Integer.parseInt(letter[i]);

        }
        System.out.println(number2);
    }
}
