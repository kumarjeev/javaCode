package app_java.Difference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListAndMap {
    public static void main(String[] args) {
        List<String> list=new ArrayList<>();//List is interface
        list.add("mike");//store single value
        list.add("adam");//order maintain
        list.add("mike");//Duplicate allow
        list.add(null);
        list.add(null);//multiple null allowed
        list.get(1);//Access index based
        System.out.println(list);
        Map<String,Integer> map=new HashMap();//Map is not part of collection(separate hierarchy).It is interface
        map.put("mike",101);//store key-value pair
        map.put("adam",102);//order not guarantee
        map.put("mike",103);//Key not allowed duplicate(replace with new one)
        map.put(null,104);//
        map.put(null,105);//one null key allowed(replace with new one)
        map.get("adam");//Access Key based
        System.out.println(map);

    }
}
