package problem;

public class Problem4 {
    public static void main(String[] args){
        Problem4 kimi = new Problem4();

    }
    public void anime2(String name){
        for(int i =0;i<name.length();i++){
            char letter = name.charAt(i);
            System.out.println(letter);
        }
    }
    public void anime3(String name){
        if(name==null||name.isEmpty()){
            System.out.println("0");
            return;
        }
        int count =0;

        for(int i=0;i<name.length();i++){
            char letter = name.charAt(i);
            if(letter==' '){
                count++;
            }
        }
        count++;
        System.out.println(count);

    }
}
