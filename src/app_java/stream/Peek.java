package app_java.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Peek {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(5,2,3,1,55,6);
        List<Integer> newList = list.stream().limit(2).peek(x -> System.out.println(x)).collect(Collectors.toList());
        System.out.println(newList);
    }
}
