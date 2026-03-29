package app_java.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Distinct {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,1,2,2,3,3);
        List<Integer> newlist = list.stream().distinct().collect(Collectors.toList());
        System.out.println(newlist);
    }
}
