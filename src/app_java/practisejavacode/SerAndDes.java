package app_java.practisejavacode;

import java.io.*;

class A implements Serializable {
    String name="jeevan";
  transient   String password="1123@";
}
public class SerAndDes {
    public static void main(String[] args) {
        A obj=new A();
        //Serialization
//        try {
//            FileOutputStream fos=new FileOutputStream("D://july//t1.ser");
//            ObjectOutputStream oos = new ObjectOutputStream(fos);
//            oos.writeObject(obj);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

        //DeSerialization
        try {
            FileInputStream fis=new FileInputStream("D://july//t1.ser");
            ObjectInputStream ois=new ObjectInputStream(fis);
            A o = (A)ois.readObject();
            System.out.println(o.name);
            System.out.println(o.password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
