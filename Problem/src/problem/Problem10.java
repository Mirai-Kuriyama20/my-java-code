package problem;

public class Problem10 {
    public void replace(String name){
        String Name = name.replace("ab","bc");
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
    public Boolean stringArray(String name,String[] array){
        Boolean letter = false ;
        for(int i =0;i<array.length;i++){
            if(name.equals(array[i])){
                letter = true;
                break;
            }
        }
        return letter;
    }
}
