public class exercise6{
    static void validator(int num){
        if(num<=0){
            throw new IllegalArgumentException("Number is equal to zero");
        }
        System.out.println("The number is positive:" + num);
        // else{
        //     System.out.println("negative");
        // }
    }
    public static void main(String[] args) {
        try{
         validator(10);   
         validator(-10);
    }catch(IllegalArgumentException e ){
System.out.println("Invalid num" + e.getMessage());
    }

}
}
