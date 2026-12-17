public class vowels {
    public static void main(String[] args) {
        String s = "Atharva";
        String[] arr= {"a","e","i","o","u"};
        int count = 0 ;
        if (s.length()>0){
            for (int i = 0 ; i<s.length();i++){
                for(int j = 0 ; j<arr.length;j++){
                    if(s.charAt(i)==arr[j].charAt(0)){
                        count++;
                    }
                }
            }
        }
System.out.println(count);
    }
}
