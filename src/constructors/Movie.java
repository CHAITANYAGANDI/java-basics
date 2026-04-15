package constructors;

public class Movie {
    String name;
    String genre;

    Movie(String n, String g){
        name = n;
        genre = g;
    }

    void movieInfo(){
        System.out.println("Movie Name: " + name);
        System.out.println("Movie Genre: " + genre);
    }

    public static void main(String[] args){
        Movie m1 = new Movie("Inception", "Sci-fi");
        m1.movieInfo();
    }
}