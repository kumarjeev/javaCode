package app_java.practisejavacode;

public class SingletonClass {
    private static final SingletonClass instance=new SingletonClass();
    private SingletonClass(){

    }
    public static SingletonClass method(){
        return instance;
    }
}
