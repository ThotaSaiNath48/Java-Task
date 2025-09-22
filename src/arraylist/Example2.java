package arraylist;

import java.util.ArrayList;

public class Example2 {
    public static void main(String args[]){

        ArrayList<String> names = new ArrayList<String>();

        names.add("Sainath");
        names.add("Dinesh");
        names.add("Hanuman");

        for (int i = 0; i< names.size(); i++){
            System.out.println (names.get(i));

        }
    }
}
