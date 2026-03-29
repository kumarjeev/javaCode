package app_java.interview;

public class CharOccur {
    public static void main(String[] args) {
        String str = "hello world";
        char ch = 'e';

        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ch) {
                count++;
            }
        }

        System.out.println("Occurrence of '" + ch + "' = " + count);

        for (int i=0;i<str.length();i++){
            if (str.charAt(i)=='l'){
                count++;
            }
        }
        System.out.println(count);
    }

}
