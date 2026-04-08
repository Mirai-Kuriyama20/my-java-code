package problem;

public class Problem5 {
    public void anime4(String name){
        if(name==null||name.isEmpty()){
            System.out.println("0");
            return;
        }
        String[] letter = name.split(" ");
        System.out.println(letter.length);
    }
    public void anime5(String name){
        String letter2 = "";
        for(int i=0;i<name.length();i++) {
            char letter = name.charAt(i);
            if(Character.isLowerCase(letter)){
                letter2 = letter2+Character.toUpperCase(letter);

            }
            else{
                letter2 = letter2 + Character.toLowerCase(letter);
            }
        }
        System.out.println(letter2);
    }
}
