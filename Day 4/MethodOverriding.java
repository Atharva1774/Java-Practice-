class animal{
    void display(){
        System.out.println("a");
    }
}
class dog extends animal{
    @Override 
    void display(){
        System.out.println("b");
    }
}
public class MethodOverriding {
    public static void main(String[] args) {
        animal Yash = new animal();
        dog Bhuvan = new dog ();
        Yash.display();
        Bhuvan.display();
    }
}

