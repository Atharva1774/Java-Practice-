import java.util.*;
public class excercise3
 {
    public static void main(String[] args) {
        Student s = new Student(101);
        Student s1 = new Student(102);
        s.Show();
        s1.Show();
    }
}

class Student {

    static String institute = "The Tech Furge Academy";
    int rno;

    Student(int rno) {
        this.rno = rno;
    }
    static Scanner sc=new Scanner(System.in);

    static void Show() {
        System.out.println("Enter your roll no:");
        int rollno=sc.nextInt();
        System.out.println(institute);
        System.out.println(rollno);
    }
}