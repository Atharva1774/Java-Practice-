enum orderstatus{
            PENDING,
            ORDERED,
            SUCCESSFULL,
            CPOMPLETED
         }
public class exercise7 {
    public static void main(String[] args) {
         System.out.println("Order Status");
         for (orderstatus status : orderstatus.values()){
            System.out.println(status);
         }
    }
}
