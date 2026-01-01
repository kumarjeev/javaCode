package app_java.practisejavacode;

import java.util.LinkedList;
import java.util.List;

public class LinkedListEx {
    public static void main(String[] args) {
        List<String > l=new LinkedList<>();
        l.add("apple");
        l.add("boll");
        l.add("cat");
        l.add(1,"xxxx");
        l.set(2,"abc");//good
        System.out.println(l.getFirst());
        System.out.println(l.getLast());
        System.out.println(l.get(1));//poor
        System.out.println(l.remove(1));//good
        //System.out.println(l.removeFirst());
        //System.out.println(l.removeLast());
        System.out.println(l.get(1));
        System.out.println(l);
    }
}
