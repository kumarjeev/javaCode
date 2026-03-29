package app_java.Difference;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class HashMapAndHashTable {
    public static void main(String[] args) {
        Map<Integer, String> hashMap = new HashMap<>();//Modern replacement → ConcurrentHashMap
        //Not synchronized,not thread safe,performance faster,Legacy Class
        hashMap.put(101,"mike");
        hashMap.put(102,"adam");
        hashMap.put(103,"stalin");
        hashMap.put(101,"xxx");
        hashMap.put(104,null);//null key(once)-value(multiple) pairs allowed
        hashMap.put(null,null);
        System.out.println(hashMap);
        Map<Integer, String> hashtable = new Hashtable<>();
        //synchronized,thread safe,performance slower,not legacy Class
        hashtable.put(101,"mike");
        hashtable.put(102,"adam");
        hashtable.put(103,"stalin");
        hashtable.put(101,"xxx");
       // hashtable.put(104,null);//Null value not allowed(NullPointerException)
        System.out.println(hashtable);
    }
}
