import java.util.ArrayList;

public class MyArrayList {
    public static void main(String[] args){
        ArrayList<String> name = new ArrayList<>();
        name.add("Yourname");
        name.add("Weathing With Your");
        name.add("clannad");
        name.add("violet evergarden");
        name.add("boku no pico");
        name.addFirst("oni chichi");
        name.addFirst("bible black");
        name.addFirst("child of the whale");
        name.addLast("The last of us");
        name.remove(1);
        name.removeLast();
        name.removeFirst();
        //name.clear();
        name.add(2,"over flow");
        name.add(3,"kimochi");
        name.set(2,"wtf");
        name.set(1,"sdyusds");
        name.set(3,"yusuke");
        name.set(4,"emma");
        name.set(5,"TTG");
        name.set(1,"rionos");
        System.out.println(name);
        System.out.println(name.get(1));
       System.out.println(name.size());
       System.out.println(name.contains("Yourname"));
       ArrayList<Integer> number = new ArrayList<>();
       number.add(1);
       number.add(3);
       number.add(23);
       number.add(12);
     ArrayList<String> animals = new ArrayList<>();
     animals.add("cat");
     animals.add("dog");
     animals.add("bird");
     animals.add("lion");
     animals.add("crocodile");
     for(String i : animals){
         System.out.println(i);
     }


    }
}
