//a try-catch block handles runtime errors (exceptions) so your program can recover gracefully instead of crashing abruptly
//You wrap "risky" code inside the try block, and define how to respond to specific errors inside the catch block.
public class trycatch {
  public static void main(String[ ] args) {
  //Try Catch
    try {
      int[] myNumbers = {1, 2, 3};
      System.out.println(myNumbers[10]);
    } catch (Exception e) {
      System.out.println("Something went wrong.");
    }
  }
}