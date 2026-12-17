class Person{
    Person(String Name,int Age){
        // this.Name = Name;
        // this.Age = Age;
        System.out.println("Person Constructor" + Name + Age);
    }
}
class Student extends Person{
    Student(String Name,int Age , int rn , String Branch){
        super(Name , Age);
        System.out.println(Name + Age +Branch + rn );
    }
}


public class Exercise1 {
    public static void main(String[] args) {
        Person Atharva  = new Person("Yash", 18);
        Student Aditya = new Student("Sumedh",20,10,"comp");
    }
}
