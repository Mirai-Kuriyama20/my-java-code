class Animal{
    public void eat(){
        System.out.println("the animal is eating");
    }
}
 class Cat extends Animal {
     @Override
     public void eat() {
         System.out.println("the Cat is eating");
     }
 }
    class Dog extends Animal{
        @Override
        public void eat(){
            System.out.println("the Dog is eating");
        }
    }
class Manga{
    public void anime(String name, String author){
        System.out.println(name+" "+author);
    }
}
class Name extends Manga{

    public void anime(String name){
        System.out.println(name);
    }
}
class Author extends Manga{
    public void anime(String author){
        System.out.println(author);
    }
}

public class inheritance {
    public static void main(String[] args) {
        Animal cat = new Cat();
        Animal dog = new Dog();
//        cat.eat();
//        dog.eat();
     Manga name = new Name();
     Manga author = new Author();

    }
}
