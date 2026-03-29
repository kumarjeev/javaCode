package app_java.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListEx {
    public static void main(String[] args) {
        List<String> arr=new ArrayList<>();
        arr.add("Apple");
        arr.add("Banana");
        arr.add("Cherry");
        //1st Approach to iterator
        Iterator<String> val=arr.iterator();
        while(val.hasNext()){
            String s = val.next();
            System.out.println(s);
        }
        //2nd Approach to iterator
        for(String s:arr){
            System.out.println(s);

        }
    }
}
