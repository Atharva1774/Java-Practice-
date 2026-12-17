public class Inheritance
 {
    public static void main(String[] args) {
       int res = 0 ;
       Demo2 obj2 = new Demo2();
      res = obj2.num3;
       Demo1 obj1= new Demo1();
       int res2 = 0;
       res2 = obj1.num1;
       int f = 0 ; 
       f=obj1.function();
       f=obj2.function();
    }
}
class Demo1{
    int num1= 10;
    int num2= 20;
    void display(){
        System.out.println("display 1");
    }
    int function(){
int sum = num1+num2;

        System.out.println("Inside Fun 1");
return sum;    }}




class Demo2{
    int num3= 30;
    int num4= 40;
    void display(){
        System.out.println("display 2");
    }
    int function(){
        int summ = num3+num4;
        
        System.out.println("Inside Fun 2");
        return summ;
    
    }
   

}
