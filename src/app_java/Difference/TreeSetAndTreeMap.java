package app_java.Difference;

import java.util.TreeMap;
import java.util.TreeSet;

public class TreeSetAndTreeMap {
    //Both are class and internal DS Red-Black Tree
    public static void main(String[] args) {
        TreeSet<Integer> treeSet = new TreeSet<>();
        //Implements Set,Data storage only values
        treeSet.add(101);//value sorted order
        treeSet.add(102);
        treeSet.add(101);//Duplicate not allowed
        treeSet.add(103);
        //treeSet.add(null);//null value not allowed(NullPointerException)
        System.out.println(treeSet);
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        //Implements Map,Data storage key-value pair
        treeMap.put(101,"mike");//sorted order based on key
        treeMap.put(102,"adam");
        treeMap.put(100,"xxx");
        treeMap.put(103,"stalin");
        treeMap.put(104,null);//key(NullPointerException) not allowed null but value(multiple) can be
        treeMap.put(100,null);//key not allowed duplicate(replace with new one(value))
        System.out.println(treeMap);
    }
}
