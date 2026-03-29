package app_java.Difference;

public class VectorAndArrayList {
    public static void main(String[] args) {

//        | Feature         | **ArrayList**       | **Vector**              |
//        | --------------- | ------------------  | ----------------------- |
//        | Synchronization | ❌ Not synchronized | ✅ Synchronized        |
//        | Thread Safety   | ❌ Not thread-safe  | ✅ Thread-safe         |
//        | Performance     | ✅ Faster           | ❌ Slower              |
//        | Legacy Class    | ❌ No               | ✅ Yes                 |
//        | Growth          | 50% increase        | 100% increase           |
//        | Enumeration     | ❌ No               | ✅ Yes                 |
//        | Preferred Use   | Single-threaded     | Multi-threaded (legacy) |
//
//        Key Points (Interview Focus)
//        Vector methods are synchronized
//        ArrayList is fast
//        Vector is old (legacy) class(Java 1.0)
//        Today → Collections.synchronizedList() preferred over Vector

//        Thread Safety Alternative (Modern Way)
//        List<String> list =Collections.synchronizedList(new ArrayList<>());
    }
}
