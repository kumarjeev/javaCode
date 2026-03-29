package app_java.javaProgram;


import java.util.HashMap;
import java.util.IdentityHashMap;

public class AddNumber {
    public static void main(String[] args) {
        IdentityHashMap<Integer,String> map=new IdentityHashMap();
        map.put(1,"a");
        map.put(4,"d");
        map.put(2,"b");
        map.put(3,"c");
        System.out.println(map);
        IdentityHashMap<Integer,String> map1=new IdentityHashMap();
        map1.put(1,"a");
        map1.put(4,"d");
        map1.put(2,"b");
        map1.put(3,"c");
        boolean equals = map.equals(map1);
        System.out.println(equals);
        System.out.println(map==map1);
    }
}
