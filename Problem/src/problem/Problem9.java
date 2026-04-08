package problem;

public class Problem9 {
    public static void main(String[] args){
        Problem9 name = new Problem9();
        name.underscore("Your name");
    }
    public void underscore(String name){
        String name2 ="";
        for(int i=0;i<name.length();i++){
            char letter = name.charAt(i);
            if(letter == ' '){
                name2 = name2 + "_";
            }
            else{
                name2 = name2 + letter;
            }
        }
        System.out.println(name2);
    }
}
