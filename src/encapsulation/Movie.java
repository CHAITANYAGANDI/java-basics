package encapsulation;

public class Movie {

    private String name;
    private String genre;

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public static void main(String[] args) {

        Movie m1 = new Movie();

        m1.setName("Inception");
        m1.setGenre("Sci-fi");
        System.out.println("Movie Name: "+m1.getName());
        System.out.println("Movie Genre: "+m1.getGenre());
    }
}
