class Book{
    String Title;
    String Author;
    int price;

    void displayBookDetails(){
        System.out.println("Title of the book:"+ Title);
        System.out.println("Author of the book:"+ Author);
        System.out.println("Price of the book:"+ price);
    }
}
public class exercise5 {
    public static void main(String[] args) {
        
    
    Book Book1 = new Book();
    Book1.Title="Dubal ke Dohe";
    Book1.Author="Aditya Dubal";
    Book1.price=69;
    Book Book2 = new Book();
    Book2.Title="Ambe ke Dohe";
    Book2.Author="Sumedh Ambawade";
    Book2.price=69;

    Book1.displayBookDetails();
    Book2.displayBookDetails();
    }
    
}
