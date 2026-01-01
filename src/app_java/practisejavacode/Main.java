package app_java.practisejavacode;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<String> arr=new ArrayList<>();//Generics only String
        arr.add("USA");
        arr.add("Germany");
        arr.add("india");
        System.out.println(arr);
//        System.out.println(arr.size());
//        arr.add(1,"India");
//        System.out.println(arr);
//        arr.remove(1);
//        arr.remove("USA");
//        System.out.println(arr);
        arr.set(1,"France");
        System.out.println(arr);
        System.out.println(arr.get(1));
        //SequencedCollection
//        System.out.println(arr.getFirst());
//        System.out.println(arr.getLast());
//        arr.removeFirst();
//        arr.removeLast();
//        System.out.println(arr);
        System.out.println(arr.reversed());
      ArrayList<Integer> arr2=new ArrayList<>();//Generics Only Integer
      arr2.add(10);
      arr2.add(22);
        System.out.println(arr2);

    }
}