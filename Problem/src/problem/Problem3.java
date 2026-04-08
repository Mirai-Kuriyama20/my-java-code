package problem;

import java.util.HashMap;
import java.util.Map;

public class Problem3 {
    public static void main(String[] args){
        Problem3 anime = new Problem3();
        //anime.anime1("your name");
        anime.countNumbers();
        anime.countNumber2();
        anime.countNumber3();
        anime.countNumber4();
        anime.countNumber5();
        anime.countNumber6();
        anime.countNumber7();
        anime.countNumber8();
        anime.countNumber9();
        anime.countNumber10();
    }
    public int anime1(String name){
        int count =0;
        for(int i =0;i<name.length();i++){
            char letter = name.charAt(i);
            if (letter>= 'a' && letter<= 'z'){
                if (!(letter=='a'||letter=='i'||letter=='u'||letter=='e'||letter=='o')){
                    count++;
                }
            }
        }
        return count;
    }
    public  void countNumbers() {

        int[] array = {1, 1, 2, 3, 2, 4, 4, 4};
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < array.length; i++) {

            // i = 0, element = 1
            // check if element is present or not
            // if not then put the value with default one.
            // if yes, get the value, increase the count, put it back
            int element = array[i];
            if (!map.containsKey(element)) {
                map.put(element, 1);
            } else {
                int count = map.get(element) + 1;
                map.put(element, count);
            }
        }
        System.out.println(map);
    }
    public void countNumber2(){
        int[] array = {1,1,1,12,22,2,2,2,2,3,3,3,3,4,4,4,4};
        HashMap<Integer,Integer> map = new HashMap<>();

        for (int i=0; i< array.length;i++){
            int element = array[i];
            if(!map.containsKey(element)){
                map.put(element,1);
            }
            else{
                int count = map.get(element) + 1;
                map.put(element,count);
            }
        }
        System.out.println(map);
    }
    public void countNumber3(){
        int[] array = {1,1,1,1,1,1,1,1,1,2,1,1,1,1,1,2};
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i< array.length;i++){
            int element = array[i];
            if(!map.containsKey(element)){
                map.put(element,1);
            }
            else{
                int count =map.get(element)+1;
                map.put(element,count);
            }
        }
        System.out.println(map);
    }
    public void countNumber4(){
        int[] array = {7,7,76,67,76,67,7,7,7,77,7,8,8,8,8,9,9,9,8,9,9,0};
        Map<Integer,Integer> number = new HashMap<>();
        for(int i=0;i< array.length;i++){
            int element = array[i];
            if(!number.containsKey(element)){
                number.put(element,1);
            }
            else{
                int count =number.get(element) +1;
                number.put(element,count);
            }
        }
    System.out.println(number);
    }
    public void countNumber5(){
        int[] array = {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,11,111};
        Map<Integer,Integer> number = new HashMap<>();
        for(int i=0;i< array.length;i++){
           int element = array[i];
           if(!number.containsKey(element)){
               number.put(element,1);
           }
           else{
               int count = number.get(element)+1;
           }
        }
    System.out.println(number);
    }
    public void countNumber6(){
        int[] array ={1,2,2,33,4,45,6,7,8,8,9,9,3,654534};
        Map<Integer,Integer> number = new HashMap<>();
        for(int i=0;i< array.length;i++){
            int element = array[i];
            if(!number.containsKey(element)){
                number.put(element,1);
            }
            else{
                int count = number.get(element)+1;
                number.put(element,count);
            }
        }
        System.out.println(number);
    }
    public void countNumber7(){
        int[] array = {1,1,1,1,1,22,2,2,2,2,2,22,2,2,2,2,2,2,3,3,3,33,3,3,3};
        Map<Integer,Integer> number = new HashMap<>();
        for(int i=0;i< array.length;i++){
            int element = array[i];
            if(!number.containsKey(element)){
                number.put(element,1);
            }
            else{
                int count = number.get(element)+1;
                number.put(element,count);
            }
        }
    System.out.println(number);
    }
    public void countNumber8(){
        char[] array ={'a','a','x','s','c','s','s','x','s','x','v','v','b','b','f','g'};
        Map<Character,Integer> letter = new HashMap<>();
        for(int i=0;i<array.length;i++){
           char element = array[i];
           if(!letter.containsKey(element)){
               letter.put(element,1);
           }
           else{
               int count = letter.get(element) + 1;
               letter.put(element,count);
           }
        }
    System.out.println(letter);
    }
    public void countNumber9(){
        String[] array ={"Your name","Maquia","Boku no pico","Anohana","Nukitashi"};
        Map<String,Integer> name = new HashMap<>();
        for(int i=0;i< array.length;i++){
            String element = array[i];
            if(!name.containsKey(element)){
                name.put(element,1);
            }
            else{
                int count = name.get(element)+1;
                name.put(element,count);
            }
        }
    System.out.println(name);
    }
    public void countNumber10(){
        double[] array = {3.11,2.2223,22.1223,44.3,3434.2,22.121,1.33};
            Map<Double,Integer> decimal = new HashMap<>();
            for(int i=0;i< array.length;i++){
                double element = array[i];
                if(!decimal.containsKey(element)){
                    decimal.put(element,1);
                }
                else{
                    int count = decimal.get(element)+1;
                    decimal.put(element,count);
                }
            }
    System.out.println(decimal);
    }
    }


