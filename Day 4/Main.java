public class Main {
    public static void main(String[] args) {
      Dad d = new Dad();
      d.fun1();
    }}
    class son{
      
    void fun1(){
        System.out.println("Inside Display");
    }
}
    class Dad extends son{
     
void fun2(){
  System.out.println("Inside Display");
}
     
    }
