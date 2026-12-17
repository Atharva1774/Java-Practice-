
public class exercise5 {
    public static void main(String[] args) {
        // Student s = new Student();
        
        
    }
}
class Student{
    {
        System.out.println("Instance Block Executed");
    }
    Student(){
        System.out.println("Student Initialized");
    }
    static {
        System.out.println("Static invoked");
    }

}

