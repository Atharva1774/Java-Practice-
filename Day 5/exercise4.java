public class exercise4 {
    public static void main(String[] args) {
        int result = 0;

        try {
          System.out.println(result);
            result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        } catch (Exception e) {
            System.out.println("Something else went wrong.");
        }
    }
}
