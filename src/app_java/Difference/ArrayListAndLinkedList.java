package app_java.Difference;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArrayListAndLinkedList {
    public static void main(String[] args) {
        ArrayList<String> objArray = new ArrayList<>();//Dynamic Array. Less memory usages
        //implement List
        objArray.add("mike");
        objArray.add("adam");
        objArray.add("alien");
        objArray.addFirst("apple");//slow insert(because shifting element)
        objArray.remove(1);//slow delete(because shifting element)
        System.out.println(objArray.get(1));//Access Fast
        System.out.println(objArray);
        LinkedList<String> objLinked = new LinkedList<>();//Doubly linked list. More memory usages
        //implement List, Deque
        objLinked.add("mike");
        objLinked.add("adam");
        objLinked.add("alien");
        objLinked.addFirst("apple");//fast insert(because no shifting element )
        objLinked.remove(1);//deletion fast(because no shifting element )
        objLinked.add(1,"xxxx");
        objLinked.set(2,"abc");//good
        System.out.println(objLinked.get(1));//Access slow
        System.out.println(objLinked);
    }
}
