package arraylist;

import java.util.ArrayList;

public class E3 {

    public static void main(String args[]){

        ArrayList<Integer> numbers = new ArrayList<Integer>();

        numbers.add(1);
        numbers.add(56);
        numbers.add(21);
        numbers.add(354);

        for (int i = 0; i < numbers.size(); i++){
            System.out.println(numbers.get(i));

        }

    }
}
