package app_java.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Skip {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(12,23,1,2,3,4);
        List<Integer> newList1 = list.stream().skip(1).collect(Collectors.toList());
        System.out.println(newList1);
        List<Integer> newList2 = list.stream().sorted().skip(2).collect(Collectors.toList());
        System.out.println(newList2);
        List<Integer> newList3 = list.stream().sorted(Comparator.reverseOrder()).skip(3).collect(Collectors.toList());
        System.out.println(newList3);
    }
}
