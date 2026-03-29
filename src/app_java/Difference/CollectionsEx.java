package app_java.Difference;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CollectionsEx {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(3, 1, 2,3,8,9);
        //Collections is a utility class and Provides utility methods like sort(),reverse(),shuffle() etc
        Collections.sort(list);
        System.out.println(list);
        Collections.reverse(list);
        System.out.println(list);
        Collections.shuffle(list);
        System.out.println(list);
    }
}
