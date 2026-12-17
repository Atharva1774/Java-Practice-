class Vechile{
    Vechile(String Brand,int Speed){
    
        System.out.println("Person Constructor" + Brand+ Speed );
    }
    void fn(){
        System.out.println("Vechile");
    }
}
class Car extends Vechile{
    Car(int carno){
        // super(Brand , Speed);
        System.out.println(Brand + Speed + carno);
    }
     void fnn(){
        System.out.println("Car");
    }
}
class Bike extends Vechile{
    Bike(String Brand,int Speed , int carno , int bikeno){
        // super(Brand , Speed);
        System.out.println(Brand + Speed + carno + bikeno);
    }
     void fnnn(){
        System.out.println("Bike");
    }

}


public class Exercise2 {
    public static void main(String[] args) {

Vechile v1 = new Vechile("Suzuki", 100);
Vechile v2 = new Vechile("Buzuki", 200);
Car c1 = new Vechile("auzuki",100);
Car c1 = new Vechile("auzuki",100);
    }
}

