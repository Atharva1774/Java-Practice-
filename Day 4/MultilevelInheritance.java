public class MultilevelInheritance {
    public static void main(String[] args) {
        Base obj1 = new Base();
        Derived obj2 = new Derived();
        Derived1 obj3 = new Derived1();
        obj1.Display();
        obj2.Display();
        obj3.Display();

    }
}
class Base{
void Display(){
    System.out.println("Base Display");
}
}
class Derived extends Base{
void Display1(){
    System.out.println("Derived Display");
}
}
class Derived1 extends Derived{
void Display2(){
    System.out.println("Derived1 Display");
}
}
