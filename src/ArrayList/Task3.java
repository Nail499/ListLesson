package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        ArrayList<String> books = new ArrayList<>();
        books.add("Harry Potter");
        books.add("The Queen");
        books.add("The Lord of the Rings");
        books.add("Don Quixote");
        String findbook;
        Boolean found = false;
        System.out.println("Zehmet olmasa istediyiniz kitabin adini daxil edin: ");
        Scanner input = new Scanner(System.in);
        findbook = input.nextLine();

        for(int i = 0; i < books.size(); i++){
            if(books.get(i).equalsIgnoreCase(findbook)){
                System.out.println("Kitab tapildi : " +  books.get(i));
                found = true;
                break;
            }

        }
        if(found == false){
            System.out.println("Kitab tapilmadi");
        }

    }
}
