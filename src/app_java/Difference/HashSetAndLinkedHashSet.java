package app_java.Difference;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class HashSetAndLinkedHashSet {
    //Both(HashSet And LinkedHashSet) are class
    public static void main(String[] args) {
        Set<String> hashSet=new HashSet<>();//Performance fast
        //Internally using Hash Table
        //Less Memory
        hashSet.add("mike");
        hashSet.add("adam");
        hashSet.add("stalin");
        hashSet.add("mike");//Duplicate Elements Not allowed(duplicate ignored)
        hashSet.add(null);//null value allowed only once
        hashSet.add(null);
        System.out.println(hashSet);//not maintain insertion order
        Set<String> linkedHashSet=new LinkedHashSet<>();//Performance slow compare to HashSet
        //Internally using Hash table and Linked list
        //More Memory
        linkedHashSet.add("mike");
        linkedHashSet.add("adam");
        linkedHashSet.add("stalin");
        linkedHashSet.add("mike");//Duplicate Elements Not allowed(duplicate ignored)
        linkedHashSet.add(null);//null value allowed only once
        linkedHashSet.add(null);
        System.out.println(linkedHashSet);//maintain insertion order
    }
}
