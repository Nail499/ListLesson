package LinkedList;

import java.util.LinkedList;
import java.util.List;

public class Task4 {
    public static void main(String[] args) {
        List<String> works = new LinkedList<>();
        works.add("Bumper");
        works.add("Lights");
        works.add("Dark");
        works.add("Sunny");

        works.removeLast();
        for(String work : works){
            System.out.println(work);
        }
    }
}
