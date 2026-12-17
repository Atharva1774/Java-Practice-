public class addition {
    public static void main(String[] args) {
        int sum = 0;
          System.out.println(sum);
        Arithmetic obj = new Arithmetic();
        sum = obj.addition(10, 20);
        System.out.println("Addition of the two number is: " + sum);
      
    }
}

class Arithmetic {
    int addition(int a, int b) {
        return a + b;
    }
}