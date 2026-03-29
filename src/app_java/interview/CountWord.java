package app_java.interview;

import java.util.StringTokenizer;

public class CountWord {
    public static void main(String[] args) {
        String str=" Hi I am Jeevan  from PSA ";
        //1.Approach
        String[] s = str.trim().split("\\s+");
        System.out.println(s.length);
        //2.Approach
        int count=0;
        for (int i = 0; i < str.length(); i++) {
            if ((i == 0 && str.charAt(i) != ' ') ||
                    (str.charAt(i) != ' ' && str.charAt(i - 1) == ' ')) {
                count++;
            }
        }
        System.out.println(count);
        //3.Approach
        StringTokenizer st = new StringTokenizer(str);
        System.out.println("Word count: " + st.countTokens());

    }
}
