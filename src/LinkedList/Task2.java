package LinkedList;

import java.util.LinkedList;
import java.util.List;

public class Task2 {
    public static void main(String[] args) {
        List<String> messages = new LinkedList<>();
        messages.add("Salam");
        messages.add("Necesiz");
        messages.add("Yaxsiyam siz");
        messages.add("Yaxsi olasiniz");
        messages.add("Adiniz nedir?");
        messages.add("Nail");

        for (String message : messages) {
            System.out.println(message);
        }
        System.out.println("=====================");

        messages.removeLast();

        for (String message : messages) {
            System.out.println(message);
        }
    }
}
