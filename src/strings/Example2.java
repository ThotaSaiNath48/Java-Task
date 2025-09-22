package strings;

public class Example2 {
    public static void main(String args[]) {

        String str1 = "Hello World"; //directly when it is created it will store in SCP
        String str2 = new String("Hello World"); // when we use new keyword it will store in heap meomory

        System.out.println(str1 = str2); // Hello World
        System.out.println(str1 == str2); // false
    }
}


