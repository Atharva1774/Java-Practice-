
import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args) {
        Map<Integer , String> Students = new HashMap<>();
        Students.put(101, "java");
        Students.put(102,"Python");
        Students.put(103,"Web Computing");

        System.out.println(Students.get(102));
        System.out.println(Students.containsKey(103));
        System.out.println(Students.size());
    }
}
