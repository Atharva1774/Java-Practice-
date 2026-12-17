class calculatormethods {
    double add(double a , double b){
return a+b;
    }
    
    double substraction(double a , double b){
return a-b;
    }
    double multiplication(double a , double b){
return a*b;
    }
    double divide(double a , double b ){
        if (b==0){
            System.out.println("Cannot divide");
            return 0 ;
        }
        return a/b;
    }
}
public class exercise4{
    public static void main(String[] args) {
        calculatormethods calculator = new calculatormethods();
        calculator.add(10, 20);
        calculator.divide(10, 2);
        calculator.multiplication(5, 2);
        calculator.substraction(5, 2);
    }
}
