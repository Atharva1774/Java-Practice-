class Product {
    String name;
    int price;
    

    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public Product() {
        System.out.println("Name is Atharva");
    }

    public Product(String name) {
        this.name = name;
    }
}

public class exercise6 {
    public static void main(String[] args) {
        Product mobile1 = new Product();
        Product mobile2 = new Product();
    
        mobile1.name = "Iqoo";
        mobile1.price = 30000;

        // Product mobile2 = new Product();
        mobile2.name = "Iqoo";
        mobile2.price = 20000;
    }
}