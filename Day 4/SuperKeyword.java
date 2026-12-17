public class SuperKeyword {
    public static void main (String[] args){
        Parent Yash = new Parent();
        Child Bhuvan = new Child();
        Bhuvan.ShowBoth();

}}
class Parent{
    void Display(){
        System.out.println("Parent Display");
    }
}
class Child extends Parent{
    @Override 
    void Display(){
      
        System.out.println("Child Display");
    }
  void ShowBoth(){

     System.out.println("ShowDisplay");
      super.Display();
    }

}
