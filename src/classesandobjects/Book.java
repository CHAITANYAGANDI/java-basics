package classesandobjects;

public class Book {
    String title;
    String author;
    double price;

    public static void main(String[] args){

        Book b1 = new Book();

        b1.title = "Hamlet";
        b1.author = "Shakespeare";
        b1.price = 35.99;

        System.out.println("Book Title: "+b1.title);
        System.out.println("Book Author: "+b1.author);
        System.out.println("Book Price: "+b1.price);
    }

}


