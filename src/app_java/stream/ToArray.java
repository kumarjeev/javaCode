package app_java.stream;

import java.util.Arrays;
import java.util.List;

public class ToArray {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4);
        Object[] array = list.stream().toArray();
  for(Object x:array){
      System.out.println(x);
  }
    }
}
