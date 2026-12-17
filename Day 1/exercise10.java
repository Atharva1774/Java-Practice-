public class exercise10{
   public static void main(String[] args){
    int price = 300;
    int quantity=5;
    float s_total=price*quantity;
    float tax = (s_total/100)*18;
    float bill = s_total+tax;
    

    System.err.println("Total Bill:"+bill);
   }
}
