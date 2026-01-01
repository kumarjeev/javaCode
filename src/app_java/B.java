package app_java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class B {
    public static void main(String[] args) {
        List<String> arr=new ArrayList<>();
        arr.add("Apple");
        arr.add("Boll");
        arr.add("cat");
        Iterator<String> val=arr.iterator();
        while (val.hasNext()){
            System.out.println(val.next());
        }

        for (String x:arr){
            System.out.println(x);
        }
        List<Long> numbers=new ArrayList<>();
        numbers.add(9876543210L);
        numbers.add(9876543211L);
        numbers.add(9876543212L);
        numbers.add(9876543213L);
        B b1=new B();

        List<Long> m=List.of(9876543210L,9876543211L,9876543212L,9876543213L);//immutable list
        b1.addMoney(m);
    }

    public void addMoney(List<Long> x){
       // x.add(9876162727L);
        for (Long l:x){
            System.out.println("Rs 500 added:"+l);
        }

    }
}
