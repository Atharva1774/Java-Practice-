class Student{
    String name;
    int rollNumber;
    String branch;

void displaydetails(){
    System.out.println("Name:" + name);
    System.out.println("rollNumber:"+ rollNumber);
    System.out.println("Branch:"+branch);
}}
public class exercise1 {
    public static void main(String[] args) {
        
        Student Student1 = new Student();
        Student1.name = "Atharva";
        Student1.rollNumber = 1;
        Student1.branch = "Computer engineering";

        Student Student2 = new Student();
        Student2.name = "Aditya";
        Student2.rollNumber = 10;
        Student2.branch= "Computer Engineering";

      Student1.displaydetails();
      Student2.displaydetails();
       
    }
  
}
