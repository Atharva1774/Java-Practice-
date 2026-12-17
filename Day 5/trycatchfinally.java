public class trycatchfinally {
    public static void main(String[] args) {
        
    
    //Try Catch Finally 
     try {
      int[] myNumbers = {1, 2, 3};
      System.out.println(myNumbers[1]);
    } catch (ArithmeticException e) {
      System.out.println("Something went wrong.");
    } finally {
      System.out.println("The 'try catch' is finished.");
    }
    }
}
