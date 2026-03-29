package app_java.Difference;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListAndSet {//Both are Interface
    public static void main(String[] args) {
        List<String> list=new ArrayList<>();//implement ArrayList and LinkedList
        list.add("Java");//maintain insertion order
        list.add("Adv Java");
        list.add("Java");//duplicate allowed
        list.add(null);
        list.add(null);//allowed multiple null value
        System.out.println(list.get(1));//Index Based Access
        System.out.println(list);
        Set<String> set=new HashSet<>();//implement HashSet,LinkedHashSet,TreeSet
        set.add("Java");//no maintain insertion order
        set.add("Adv Java");
        set.add("Java");//not duplicate allowed(ignore)
        set.add(null);
        set.add(null);//allowed only one null value
//        System.out.println(set.get(1));//not Index Based Access
        System.out.println(set);
    }
}
