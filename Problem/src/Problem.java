import java.util.HashMap;

public class Problem {
    public static void main(String[] args){
        Problem kimi = new Problem();
        System.out.println(kimi.stringToIngoreCase("Your name","YOUR NAme"));
        System.out.println(kimi.isSortedArray(new int[]{5,4,3,3,2,1}));

    }
    public boolean stringToIngoreCase(String name1,String name2){
       name1 = name1.toLowerCase();
       name2 = name2.toLowerCase();
        boolean letter= false;
        if(name1.equals(name2)){
            letter = true;
        }
        return letter;
    }
    public boolean isSortedArray(int[] array) {

        return isAscending(array) || isDscending(array);
    }
    public boolean isDscending(int[] number){
        boolean array = true;
       for(int i=0;i< number.length-1;i++){
           if(number[i]>=number[i+1]){
              continue;

           }else{
               array = false;
               break;
           }
       }
     return array;
    }
    public boolean isAscending(int[] number){
        boolean array = true;
        for(int i=0;i< number.length-1;i++){
            if(number[i]<=number[i+1]){
                continue;

            }else{
                array = false;
                break;
            }
        }
        return array;
    }

}

