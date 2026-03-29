package app_java.Difference;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class HashSetAndHashMap {
    public static void main(String[] args) {
        Set<String> hashSet = new HashSet<>();
        //internally uses HashMap
        hashSet.add("mike");//Data storage only value
        hashSet.add("adam");
        hashSet.add("stalin");
        hashSet.add("mike");//Not allowed duplicate value(duplicate ignored)
        hashSet.add(null);//only one null value allowed
        hashSet.add(null);
        System.out.println(hashSet);
        Map<Integer, String> hashMap = new HashMap<>();
        //Internally uses Hash Table.
        hashMap.put(100,"mike");//Data storage key-value pair
        hashMap.put(101,"adam");
        hashMap.put(102,"stalin");
        hashMap.put(103,"mike");//allowed duplicate only value(Not key(replace with new one))
        hashMap.put(101,"xxx");//key duplicate → value replaced
        hashMap.put(null,"one");
        hashMap.put(null,"2");//one null key allowed(replace with new one)
        hashMap.put(104,null);
        hashMap.put(105,null);//multiple null value allowed
        System.out.println(hashMap);
        //Both(HashSetAndHashMap) are No order guarantee and Performance fast
    }
}
