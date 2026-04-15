package constructors;

public class Book {

    String title;
    double price;

    Book(String t, double p){

        title = t;
        price = p;
    }

    public static void main(String[] arg){

        Book b1 = new Book("Hamlet",39.99);

        System.out.println("Book title: "+b1.title);
        System.out.println("Book price: "+b1.price);

    }
}
