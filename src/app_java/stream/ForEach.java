package app_java.stream;

import java.util.List;
import java.util.stream.Collectors;

public class ForEach {
    public static void main(String[] args) {
        List<Integer> list=List.of(1,2,34,4);
        list.stream().peek(System.out::println).collect(Collectors.toList());
    }
}
