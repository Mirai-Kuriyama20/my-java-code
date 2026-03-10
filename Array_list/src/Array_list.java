import java.util.ArrayList;
public class Array_list {
    public static void main(String[] args){
        ArrayList human = new ArrayList<>();
        human.add(1);
        human.add("em yeu anh");
        human.add('s');
        human.add(true);
        human.add(false);
        human.add(1000);
        System.out.println("human size:"+ human.size());
        for (int i=0;i<human.size();i++){
            System.out.println("each human size:"+ human.get(i));

        }
        System.out.println("the human number:"+human.get(5));
    }

}
