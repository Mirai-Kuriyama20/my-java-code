package exception;

import java.util.ArrayList;

public class MyException {
    public static void main(String[] args){
        ArrayList<String> human = new ArrayList<>();
        human.add("mirai");
       try{
           human.get(2);
       }catch(Exception e){
           System.out.println("please enter the name");
       }
       System.out.println(human);
    }
}