package app_java.stream;

import java.util.List;
import java.util.stream.Collectors;

public class Filter {
    public static void main(String[] args) {
        List<Integer> list=List.of(12,22,12,1,2,2);
        List<Integer> newList = list.stream().filter(x -> x > 10).collect(Collectors.toList());
        System.out.println(newList);
    }
}
