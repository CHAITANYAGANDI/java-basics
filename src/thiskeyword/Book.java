package thiskeyword;

public class Book {


        String title;
        double price;

        Book(String title, double price){

            this.title = title;
            this.price = price;
        }

        public static void main(String[] arg){

            Book b1 = new Book("Hamlet",39.99);

            System.out.println("Book title: "+b1.title);
            System.out.println("Book price: "+b1.price);

        }
    }

