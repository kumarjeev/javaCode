package app_java.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MutableAndImmutableList {
    public static void main(String[] args) {
        List<Long> numbers=new ArrayList<>();//Mutable list
        numbers.add(9876543210L);
        numbers.add(9876543211L);
        numbers.add(9876543212L);
        numbers.add(9876543213L);
        MutableAndImmutableList b1=new MutableAndImmutableList();

        List<Long> m=List.of(9876543210L,9876543211L,9876543212L,9876543213L);//Immutable list
        b1.addMoney(m);
    }

    public void addMoney(List<Long> x){
        x.add(9876162727L);
        for (Long l:x){
            System.out.println("Rs 500 added:"+l);
        }

    }
}
