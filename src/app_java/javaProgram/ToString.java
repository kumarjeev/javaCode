package app_java.javaProgram;
public class ToString {
    int id;
    String name;
    ToString(int id,String name){
        this.id=id;
        this.name=name;
    }
    @Override
    public String toString() {
        return "id=" + id + ", name='" + name + "'";
    }
    public static void main(String[] args) {
        ToString a=new ToString(1,"ko");
        System.out.println(a);
    }
}
