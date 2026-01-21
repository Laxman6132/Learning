import java.util.*;
import java.util.LinkedList;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        HashMap<String,String> sub = new HashMap<String,String>();
        sub.put("I","V");
        sub.put("I","X");
        sub.put("X","L");
        sub.put("X","C");
        sub.put("C","D");
        sub.put("C","M");
        System.out.println(sub.get("I"));
        String s = "ja va 123 *&";
        char[] arr = s.toCharArray();
        char n = 's';
        System.out.println("Hello world");
    }
}
