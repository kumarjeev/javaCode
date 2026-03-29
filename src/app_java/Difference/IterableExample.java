package app_java.Difference;

import java.util.ArrayList;
import java.util.List;

public class IterableExample {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("mike");
        list.add("Java");
        list.add("kam");
        list.add("alien");
        for (String s : list) {   // works because List is Iterable
            System.out.println(s);
        }
    }
}
