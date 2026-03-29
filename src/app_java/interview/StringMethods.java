package app_java.interview;
public class StringMethods {
    public static void main(String[] args) {
        String str="Hello world Hi PSA Academy";
        System.out.println(str.charAt(1));
        System.out.println(str.indexOf("world"));
        System.out.println(str.indexOf('H'));
        System.out.println(str.indexOf('l',1));
        System.out.println(str.indexOf("world",0));
        System.out.println(str.indexOf('l',1,4));
        String[] s = str.split(" ");
        System.out.println(s.length);
        String[] s1 = str.split(" ", 2);
        System.out.println(s1.length);
        System.out.println(str.startsWith("H"));
        System.out.println(str.startsWith("Hello", 0));
        System.out.println(str.replaceAll("A", "*"));
        String s3="ABC";
        String s4="ABC";
        String s5=new String("ABC");
        System.out.println(s3==s4);
        System.out.println(s3==s5);
        System.out.println(s3.equals(s4));
        System.out.println(s3.equals(s5));

    }
}
