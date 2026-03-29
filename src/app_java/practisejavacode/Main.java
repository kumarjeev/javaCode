package app_java.practisejavacode;

class Base {
    Base() {
        init();
    }

    void init() {
        System.out.println(x);
    }

    int x = 1;
}
class Sub extends Base{
    int x=2;
    Sub(){}
    @Override
    void init() {
        System.out.println(x);
    }
}
public class Main {

    public static void main(String[] args) {
        new Sub();
    }

}