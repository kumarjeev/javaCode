package app_java.Difference;

import java.util.ArrayList;

public class ArrayAndArrayList {
    public static void main(String[] args) {
        int[] arr1={1,2,4,3};
        int [] arr=new int[4];//Array has fixed(static) Size. primitive+object data type
        //performance faster and Method limited,generic not supported
        //Not part of collection
        arr[0]=100;
        arr[1]=101;
        arr[2]=102;
        arr[3]=103;
       // arr[4]=null; //array allowed null value in String array
        System.out.println(arr[1]);

        ArrayList<Integer> list=new ArrayList<>();//ArrayList has dynamic(grow/shrink) Size.Datatype only object
        //performance slower(compare to array) and many built in methods,generic supported
        //part of collection
        list.add(100);
        list.add(101);
        list.add(102);
        list.add(103);
        list.add(null);//null value allowed
        System.out.println(list);
    }
}
