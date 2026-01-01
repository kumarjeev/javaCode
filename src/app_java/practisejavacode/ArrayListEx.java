package app_java.practisejavacode;

import java.util.ArrayList;
import java.util.List;

public class ArrayListEx {
    public static void main(String[] args) {
        List<String> arr=new ArrayList<>();
        arr.add("Apple");
        arr.add("Banana");
        arr.add("Cherry");
//        Iterator<String> val=arr.iterator();
//        while(val.hasNext()){
//            String s = val.next();
//            System.out.println(s);
//        }
//        2nd Method to iterator
        for(String s:arr){
            System.out.println(s);
        }
    }
}
