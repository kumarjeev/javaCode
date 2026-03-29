package app_java.practisejavacode;

import java.util.ArrayList;
import java.util.Arrays;

public class SubList {
    public static void main(String[] args) {
        ArrayList<Integer> list= new ArrayList<>();
        list.add(2);
        list.add(1);
        list.add(4);
        list.add(5);
        list.add(2);
        list.add(1);
        list.add(4);
        list.add(6);
        System.out.println(list);
        System.out.println(list.subList(1,6));
    }
}
