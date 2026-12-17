public class throww{
    static void checkage(int age){
        if(age < 18){
            throw new ArithmeticException ("Greater than 18");
        }
        else {
            System.out.println("Arithmetic Exception");
        }
    }
        public static void main(String[] args){
            checkage(15);
        }

}

