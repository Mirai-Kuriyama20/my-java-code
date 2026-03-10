package constructor;

import java.util.ArrayList;

public class NewProblem {
    public static void main(String[] args){
        int a=0;
        int[] x ={1,2,3,4,5,6,7,8,9,10};
        for(int i=0;i<x.length;i++){
             a+=x[i];
        }
        System.out.println(a);
        NewProblem ma = new NewProblem();
        ma.sumOfList();
        ma.character();
        ma.myAnime();
    }
    public void sumOfList(){
        ArrayList<Integer> number = new  ArrayList<>();
        number.add(1);
        number.add(2);
        number.add(3);
        number.add(4);
        number.add(5);
        number.add(6);
        number.add(7);
        number.add(8);
        number.add(9);
        number.add(10);
        int sum=0;
        for(int i =0;i<number.size();i++){
            sum+=number.get(i);
        }
        System.out.println(sum);
    }
    public void character(){
        String name ="Your name";
        int count =0;
        for(int i=0;i<name.length();i++){
            char anime = name.charAt(i);
            if(anime=='a'||anime=='i'||anime=='u'||anime=='e'||anime=='o'){
                count+=1;
                System.out.println(anime);
            }

        }
    }
    public void myAnime(){
        ArrayList<Character> list = new ArrayList<>();
        list.add('m');
        list.add('a');
        list.add('q');
        list.add('u');
        list.add('i');
        list.add('a');
        int count =0;
       for(int i=0;i<list.size();i++){
           if(list.get(i)=='a'||list.get(i)=='i'||list.get(i)=='u'||list.get(i)=='e'||list.get(i)=='o'){
               count+=1;
           }
       }
        System.out.println(count);
    }


}
