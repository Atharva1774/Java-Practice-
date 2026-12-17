public class breakcontinue {
    public static void main(String[] args) {
        
        for (int x=0;x<=10;x++){
            if(x==3){
                continue;
            }
            if (x==7){
                break;
            }
            System.out.println(x);
        }
    }
}
