package app_java.Difference;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Vector;

public class VectorAndQueue {
    //Vector is a class and Queue is an interface
    public static void main(String[] args) {
        Vector<String> vector=new Vector<>();
        vector.add("mike");//Vector have only add() for adding element
        vector.add("alien");
        vector.add("mike");
        vector.add("adam");
        System.out.println(vector);
        vector.remove(0);
        //vector.removeLast();
        System.out.println(vector);
        System.out.println(vector.get(1));

        Queue<String> queue=new LinkedList<>();
        queue.add("mike");
        queue.offer("alien");//Vector have add()&offer() for adding element
        queue.add("mike");
        queue.add("adam");
        System.out.println(queue);
        System.out.println(queue.poll());
        System.out.println(queue.peek());
    }
}
//incomplite