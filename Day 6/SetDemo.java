import java.util.HashSet;
import java.util.Set;
public class SetDemo {
    public static void main(String[] args) {
        
    Set<String> courses = new HashSet<>();
System.out.println(courses.add("Java"));
System.out.println(courses.add("python"));
System.out.println(courses.add("web computing"));

System.out.println("Courses:" + courses);
System.out.println("Course contain java? " +courses.contains("java") );
System.out.println("Courses Size" + courses.size());
    }


}
