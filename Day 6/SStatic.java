public class SStatic {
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

    static void Show() {
        System.out.println(institute);
    }
}