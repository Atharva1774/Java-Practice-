public class arraycalculations {
    public static void main(String[] args) {
        int [] a= {10,20,30,40,50,60};
        int sum = 0 ; 
        for (int i =0; i<a.length; i++){
        
            sum += a[i];
            
    }
    System.out.println(sum);

    int average = sum/a.length;
    System.out.println(average);

    int max =0;
    int min =0;
    // int k;
    for(int k=0;k<a.length;k++){if (a[k]>a[max]){
        max=k;
    }
    if (a[k]<a[min]){
        min= k; 
    }}
    
}
}

