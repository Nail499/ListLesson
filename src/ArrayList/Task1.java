package ArrayList;

import java.util.ArrayList;
import java.util.List;

public class Task1 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Arif");
        names.add("Elcin");
        names.add("Famil");
        names.add("Nail");
        names.add("Bedir");
        System.out.println(names);

        names.remove("Bedir");
        System.out.println(names);

    }

}
