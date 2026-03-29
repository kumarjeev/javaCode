package app_java.Difference;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class HashMapAndLinkedHashMap {
    //Both are Class
    public static void main(String[] args) {
        HashMap<Integer, String> hashMap = new HashMap<>();
        //HashMap Data structure hashTable and performance faster
        //Memory Usage less
        hashMap.put(101,"mike");//it is random order
        hashMap.put(102,null);
        hashMap.put(100,"stalin");
        hashMap.put(null,null);//Null Key One allowed and value Multiple allowed
        System.out.println(hashMap);
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();
        //LinkedHashMap Data structure hashTable+doubly linkedlist and performance slower
        //Memory Usage more
        linkedHashMap.put(101,"mike");//it maintains insertion order
        linkedHashMap.put(102,null);
        linkedHashMap.put(100,"stalin");
        linkedHashMap.put(null,null);//Null Key One allowed and value Multiple allowed
        System.out.println(linkedHashMap);
    }
}
