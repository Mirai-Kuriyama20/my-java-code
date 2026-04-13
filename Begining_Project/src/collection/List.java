package collection;

import java.util.ArrayList;

public class List {
    public static void Show(){
    ArrayList<Integer> list = new ArrayList<>();
    list.add(1);
    list.add(2);
    list.add(3);
    list.add(4);
    list.add(5);
    list.set(4,10000);
    list.removeFirst();
        System.out.println(list);
        System.out.println(list.getFirst());
        System.out.println(list.getLast());
        System.out.println(list.indexOf(4));
        System.out.println(list.subList(1,4));
    }
}
