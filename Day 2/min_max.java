public class min_max {
    public static void main(String[] args) {
        int [] a= {10,20,30,40,50,60};
    int max =0;
    int min =0;
    // int k;
    for(int k=0;k<a.length;k++)
        {
            if (a[k]>a[max])
                {
        max=k;
    }
    if (a[k]<a[min]){
        min= k; 
    }}
    System.out.println(a[min]);
    System.out.println(a[max]);
    
}
}

