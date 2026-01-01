package app_java.practisejavacode;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTime {
    public static void main(String[] args) {
        Date d=new Date();
        System.out.println(d);
        long time = d.getTime();
        Date futureDate=new Date(time+86400000);
        System.out.println(futureDate);
        Date d1=new Date(200,1,1);
        System.out.println(d1);
        Date d2=new Date(124,1,1);
        System.out.println(d2);
        SimpleDateFormat simpleDateFormat1 = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat simpleDateFormat2= new SimpleDateFormat("yy-MMM-dd");
        SimpleDateFormat simpleDateFormat3= new SimpleDateFormat("yy-MMMM-dd");
        String format1 = simpleDateFormat1.format(d2);
        String format2 = simpleDateFormat2.format(d2);
        String format3 = simpleDateFormat3.format(d2);
        System.out.println(format1);
        System.out.println(format2);
        System.out.println(format3);
    }
}
