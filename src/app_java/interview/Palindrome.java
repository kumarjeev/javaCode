package app_java.interview;

public class Palindrome {
    public static void main(String[] args) {
        int num=121;
        int original=num;
        int reverse=0;
        while (num !=0){
           int rem=num%10;
           reverse=reverse*10+rem;
           num=num/10;
        }
        if (original==reverse){
            System.out.println(original+"yes"+reverse);
        }else {
            System.out.println(original+"No"+reverse);
        }
        String str="madam";
        String rev="";
        for (int i=str.length()-1;i>=0;i--){
            rev=rev+str.charAt(i);
        }
        if (str.equals(rev)){
            System.out.println(str+"->Palindrome->"+rev);
        }else {
            System.out.println(str+"->Not Palindrome->"+rev);
        }
    }
}
