package arraylist;

import java.util.ArrayList;
import java.util.Objects;

public class E4 {

    public static void main(String args[]){

       // it is alo vaild it new  ArrayList<Object> data = new ArrayList<>();

        ArrayList<Object> data = new ArrayList<Object>(); // this is the old way of using before java 7


        data.add("Sainath");
        data.add(22);
        data.add(46.8f);
        data.add(897879251L);
        data.add(789.09);
        data.add('T');
        data.add(true);

        System.out.println(data);

        System.out.println(data.get(2));

    }
}
