class animal{
    void sound(){
        System.out.println("Animal Sound");
    }
}
class Dog extends animal{ 
    @Override
    void sound(){
        System.out.println("Dog Sound"); 
}
}
class Cat extends animal{
        @Override
    void sound(){
        System.out.println("Cat Sound"); 

}
}

public class Polymorphism {
    public static void main(String[] args) {
        animal a1 = new Dog();
        animal a2 = new Cat();
        a1.sound();
        a2.sound();
    }
}



