package LinkedList;

import java.util.LinkedList;
import java.util.List;

public class Task1 {
    public static void main(String[] args) {
        List<String> names = new LinkedList<>();
        names.add("Nail");
        names.add("Famil");
        names.add("Karim");
        names.add("Fuad");
        names.add("Tahir");
        names.add("Nihad");

        for(String name : names){
            System.out.println(name);
        }
        System.out.println("--------------------");

        System.out.println("Yeni VIP gelen shexs : ");
        names.addFirst("Ramal");
        System.out.println(names.getFirst());
        System.out.println("-----------------------");

        names.removeLast();

        for(String name : names){
            System.out.println(name);
        }


    }
}
