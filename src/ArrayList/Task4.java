package ArrayList;

import java.util.ArrayList;

public class Task4 {
    public static void main(String[] args) {
        ArrayList<Double> weights = new ArrayList<>();
        weights.add(6.5);
        weights.add(2.5);
        weights.add(1.5);
        weights.add(5.5);
        weights.add(8.5);
        weights.add(7.5);

        ArrayList<Double> weights2 = new ArrayList<>();

        for(int i = 0; i < weights.size(); i++){
            if(weights.get(i)>5){
                weights2.add(weights.get(i));
            }
        }
        System.out.println("Cekisi 5 kq dan cox olanlar :  " + weights2);
    }
}
