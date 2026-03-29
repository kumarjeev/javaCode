package app_java.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Limit {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(10,23,12,23,45);
        List<Integer> newList = list.stream().limit(2).collect(Collectors.toList());
        System.out.println(newList);
        List<Integer> newList1= list.stream().skip(3).limit(1).collect(Collectors.toList());
        System.out.println(newList1);
    }
}
