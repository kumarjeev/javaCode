package app_java.Difference;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionEx {
    public static void main(String[] args) {
        Collection<String> col = new ArrayList<>();
        //Collection is an interface and several method in it like add(),remove() etc
        //Purpose of interface.it is representing a group of objects
        col.add("Java");
        col.add("Spring");
        col.remove("Java");
        System.out.println(col);
        System.out.println(col.size());
    }
}
