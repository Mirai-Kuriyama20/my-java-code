package problem;

public class Problem6 {
    public void sumEvenNumberInArray(){
        int[] number ={1,22,3,4,5};
        int sub = 0;
        for(int i=0;i<number.length;i++){
            if(number[i]%2==1){
                sub += number[i];
            }
        }
        System.out.println(sub);
    }

}
