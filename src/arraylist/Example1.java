package arraylist;


import java.util.ArrayList;

public class Example1 {

    public static void main(String args[]){

        ArrayList<String> languages = new ArrayList<String>();

        languages.add("Telugu"); // 0
        languages.add("English"); // 1
        languages.add("Kannada"); // 2
        languages.add("Hindi"); //3
        languages.add("French"); //4

        languages.set(4, "Spanish"); // for changing the elements or items from the arraylist we use this set() method

        languages.remove(3); // for removing the elements or items from arraylist then we need to use remove() method

        System.out.println(languages);

        System.out.println(languages.get(1)); // for getting the elements or litems form arraylist we need to use get() method.

        System.out.println(languages.size()); // fro knowing size of the array we use this size() method

    }
}
