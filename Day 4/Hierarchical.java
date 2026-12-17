public class Hierarchical {
    public static void main(String[] args) {
        Shape Shape1 = new Shape();
        Shape Shape2 = new Shape();
        Shape Shape3 = new Shape();
        Shape1.describe();
        Shape2.describe();
        Shape3.describe();

    }
}
class Shape {
    void describe(){
        System.out.println("I am in a shape");
    }
}
class Circle extends Shape {
    void drawCircle(){
        System.out.println("Drawing Circle");
    }
}
class Rectangle extends Shape {
    void drawRectangle(){
        System.out.println("Drawing Rectangle");
    }
}
