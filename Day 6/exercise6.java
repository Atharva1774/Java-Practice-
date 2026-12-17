import java.util.*;
public class exercise6 {
        static int sum(int... numbers){
            int total = 0 ; 
            for (int n:numbers){
                total = total + n ;
            }
            return total ;
        }
   
    
    public static void main(String[] args) {
     System.out.println(sum(10,29,39));
    }
}

