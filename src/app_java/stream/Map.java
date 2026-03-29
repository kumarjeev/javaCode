package app_java.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Map {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4,5);
        List<Integer> newList = list.stream().map(x -> x + 10).collect(Collectors.toList());
        System.out.println(newList);
        List<String> str= List.of("ab","bc","nj");
        List<String> newStr = str.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(newStr);
    }
}
