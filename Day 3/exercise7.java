class Person{
    int age ;
    String Name;

    public Person(int age, String Name) {
        this.age = age;
        this.Name = Name;
    }

    
    void DisplayPersonsDetails(){
          System.out.println("Name of the person:"+Name);
        System.out.println("Age of the Person:"+ age);
    
    }
}

public class exercise7 {
    public static void main(String[] args) {

        Person person1 = new Person(18, "Lok");
        Person person2 = new Person(20,"Adi");
        
        person1.DisplayPersonsDetails();
        person2.DisplayPersonsDetails();
    }
    
}
