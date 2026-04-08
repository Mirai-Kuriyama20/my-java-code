package problem;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MapAndSet {
    public static void main(String[] args){
        MapAndSet Kimi = new MapAndSet();
        Kimi.name();
        HashSet<String> food = new HashSet<>();
        food.add("banana");
        food.add("apple");
        food.add("organ");
        food.add("pineapple");
        food.add("kimchi");
        food.add("peach");
        food.add("pie");
        System.out.println(food.contains("concat"));
        MapAndSet kimi = new MapAndSet();
        kimi.number();
        kimi.animal();
        kimi.anime();
        kimi.letter();
        kimi.isnumber(10000);
        System.out.println(kimi.sport());
    }
    public void name(){
        HashMap<String,Integer> name = new HashMap<>();
        name.put("Mai",1);
        name.put("Hoa",2);
        name.put("Ngoc",3);
        name.put("Hoang",4);
        System.out.println(name);
    }
    public void number(){
        HashSet<Integer> number = new HashSet<>();
        number.add(1);
        number.add(2);
        number.add(3);
        number.add(4);
        number.add(5);
        number.add(6);
        number.add(7);
        number.remove(1);
        System.out.println(number.size());
        System.out.println(number.contains(1));
    }
    public void animal(){
        Map<String,Integer> animal = new HashMap<>();
        animal.put("squid",20000);
        animal.put("fish",32000);
        animal.put("pig",10000);
        animal.put("tiger",20000);
        animal.put("lion",23000);
        animal.put("panda",20000);
        System.out.println(animal);
    }
    public void anime(){
        Map<String,Character> anime = new HashMap<>();
        anime.put("Your name",'Y');
        anime.put("rionos",'M');
        anime.put("Yui ishikawa",'Y');
        anime.put("Natsuki Hanae",'K');
        anime.put("Anohana",'H');
        System.out.println(anime);
    }
    public String sport(){
        Set<String> sport = new HashSet<>();
        sport.add("football");
        sport.add("pickle");
        sport.add("tennis");
        sport.add("basketball");
        sport.add("dodge ball");
        return sport.toString();
    }
    public void letter(){
        Set<Character> letter = new HashSet<>();
        letter.add('s');
        letter.add('c');
        letter.add('d');
        letter.add('x');
        letter.add('d');
        letter.add('q');
        System.out.println(letter);
    }
    public Boolean isnumber(int price){
        Map<String,Integer> bread = new HashMap<>();
        bread.put("banh my",10000);
        bread.put("bun",12000);
        bread.put("pho",30000);
        System.out.println(bread.containsValue(10000));
        return true;
    }
}
