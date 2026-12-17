class Invalidmarks extends Exception{
    public Invalidmarks (String msg){
    super(msg);
    }
}
public class exercise10 {
    static void validatemarks(int marks) throws Invalidmarks{
if(marks<0 || marks>100){
    throw new Invalidmarks("Invalid Marks" + marks);
}
System.out.println("Valid Marks" + marks);


    }

    public static void main(String[] args) {
        int marks = 50 ; 
        try{
            validatemarks(marks);
        }catch(Invalidmarks e){
            System.out.println(e.getMessage());
        }
    }
}
