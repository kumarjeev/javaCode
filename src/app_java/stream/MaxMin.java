package app_java.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MaxMin {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,21,1,2,3,4);
        Integer max = list.stream().max(Comparator.naturalOrder()).get();
        System.out.println(max);
        Integer min = list.stream().min(Comparator.naturalOrder()).get();
        System.out.println(min);
    }
}
