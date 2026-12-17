public class mtdoverloading {
    public static void main(String[] args) {
        OverloadingMethod obj = new OverloadingMethod();

        System.out.println(obj.addition(10, 20));        // 2 int parameters
        System.out.println(obj.addition(10, 20, 30));    // 3 int parameters
        System.out.println(obj.addition(1.5, 2.5, 3.5)); // 3 double parameters
    }
}

class OverloadingMethod {
    int addition(int a, int b) {
        return a + b;
    }

    int addition(int a, int b, int c) {
        return a + b + c;
    }

    double addition(double a, double b, double c) {
        return a + b + c;
    }
}
