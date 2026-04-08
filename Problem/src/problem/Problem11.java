package problem;

public class Problem11 {
    public void booleanString(String name){
        char letter = 'a';
        boolean isLetter = false;
        for(int i=0;i<name.length();i++){
            char letter2 = name.charAt(i);
            if(letter==letter2){
                isLetter =true;
                break;
            }
        }
        System.out.println(isLetter);
    }

    public void booleanArray(int number){
        int[] array = {1,2,3,4,5,6};
        boolean number2 = false;
        for(int i=0;i<array.length;i++){
            System.out.println(array[i]);
            if(number==array[i]){
                number2 = true;
                break;
            }
        }
        System.out.println(number2);
    }
}
