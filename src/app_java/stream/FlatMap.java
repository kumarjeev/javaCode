package app_java.stream;

import java.util.List;
import java.util.stream.Collectors;

public class FlatMap {
    public static void main(String[] args) {
        List<List<Integer>> list1=List.of(List.of(1,2,3,4),List.of(5,6,7,8));
        List<Integer> result2 = list1.stream().flatMap(x -> x.stream()).collect(Collectors.toList());

        System.out.println(result2);
    }
}
