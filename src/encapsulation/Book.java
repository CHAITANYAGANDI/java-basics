package encapsulation;

public class Book {

    private String title;
    private double price;

    public void setTitle(String title){

        this.title = title;
    }

    public void setPrice(double price){

        this.price = price;
    }

    public String getTitle(){

        return title;

    }

    public double getPrice(){

        return price;
    }

    public static void main(String[] args){

        Book b1 = new Book();

        b1.setTitle("Hamlet");
        b1.setPrice(89.99);

        System.out.println("Book Title: "+b1.getTitle());
        System.out.println("Book Price: "+b1.getPrice());
    }
}
