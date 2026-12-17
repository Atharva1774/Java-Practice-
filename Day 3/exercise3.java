class rectangle {
    double length ;
    double breadth ;
    double calculatearea(){
        return length*breadth;
    }
    double perimeter(){
         return 2 * (length + breadth);
    }
    public class exercise3 {
        public static void main(String[] args) {
            rectangle rectangle1 = new rectangle();
            rectangle1.length= 10;
            rectangle1.breadth= 20;
            rectangle rectangle2 = new rectangle();
            rectangle2.length= 60;
            rectangle2.breadth= 40;
            rectangle rectangle3 = new rectangle();
            rectangle3.length= 20;
            rectangle3.breadth= 30;

            rectangle1.calculatearea();
            rectangle2.calculatearea();
            rectangle3.calculatearea();
            rectangle1.perimeter();
            rectangle2.perimeter();
            rectangle3.perimeter();
        }
    }
}


