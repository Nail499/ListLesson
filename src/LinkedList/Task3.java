package LinkedList;

import java.util.LinkedList;
import java.util.List;

public class Task3 {
    public static void main(String[] args) {
        List<String> countries = new LinkedList<>();
        countries.add("Germany");
        countries.add("India");
        countries.add("United Kingdom");
        countries.add("United States");
        countries.add("Turkiye");

        countries.add(3,"Azerbaijan");
        countries.removeLast();

        for(String country : countries){
            System.out.println(country);
        }
    }
}
