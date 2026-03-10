package constructor;
// Purpose is to initialize the variables
// constructor should be the same name as class
// constructor is special type of function
// If we don't create constructor then, default empty constructor is created by java.
// constructor overloading
public class Constructor { public static void main(String[] args){
    Anime anime = new Anime(1998,"sailor moon","adam");
    Anime anime1 =new Anime(2005);
    Anime anime2 = new Anime("auto memory doll","kana Akatsuki");
    Anime anime3 = new Anime();
}
}
class Anime{
    int year;
    String name;
    String author;
    Anime(int year, String name, String author){
        this.year = year;
        this.name = name;
        this.author = author;
    }
    Anime(int year){
        this.year = year;
    }
    Anime(String name,String author){
        this.name = name;
        this.author = author;
    }
    Anime(){

    }
}
