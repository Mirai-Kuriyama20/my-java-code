package collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

class Collection {
    public static void show(){
        ArrayList<String> collection = new ArrayList<>();
        collection.add("your name");
        collection.add("weathing with you");
        collection.add("garden of word");
        collection.remove(1);

     for (String item : collection){
         System.out.println(item);
     }
        System.out.println(collection.contains("your name"));
        System.out.println(collection.size());

    }

}
class SetDemon{
    public static void set(){
        Set<String> set = new HashSet<>();
        Set<String> set1 = new HashSet<>();
        set.add("your name");
        set.add("Violet Evergarden");
        set.add("Maquia when the promised flower");
        set1.add("my name");
        //set.addAll(set1);
        set.retainAll(set1);
        //set.removeAll(set1);
        System.out.println(set);
    }
}
public class Main{
    public static void main(String[] args) {
        System.out.println("good bye");
        Collection.show();
        List.Show();
        SetDemon.set();
    }

}

