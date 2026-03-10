import javax.xml.namespace.QName;
import java.lang.reflect.Array;
public class Main {
    public static void main(String[] args) {
        Main kimochi = new Main();
        String name = "violet evergraden";
        int count = 0;
        for (int i = 0; i < name.length(); i++) {
            char letter = name.charAt(i);
            if (letter >= 'a' && letter <= 'z') {
                if (!(letter == 'a' || letter == 'i' || letter == 'u' || letter == 'e' || letter == 'o')) {
                    count++;
                }
            }
        }
//     kimochi.anime("violet evergraden");
//        kimochi.anime2("violet evergraden");
//        kimochi.anime3("");
//        kimochi.anime4("");
//        kimochi.anime5("Kimochi");
//        kimochi.sumEvenNumberInArray();
//        kimochi.stringNumberSum();
//       System.out.println();
//        System.out.println(count);
//        System.out.println(kimochi.anime1("violet evergraden"));
//        kimochi.palindrome("noon");
//        kimochi.underscore("My Name");
        //kimochi.booleanArray(3);
        //kimochi.booleanString("bby");
        //kimochi.stringArray("Your name",new String[]{"Naruto", "Attack on tital", "Solo leveling", "Your name"});
    }
}
