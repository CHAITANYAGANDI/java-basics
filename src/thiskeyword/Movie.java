package thiskeyword;

public class Movie {

    String name;
    String genre;

    Movie(String name, String genre){
        this.name = name;
        this.genre = genre;
    }

    void movieInfo(){
        System.out.println("Movie Name: " + this.name);
        System.out.println("Movie Genre: " + this.genre);
    }

    public static void main(String[] args){
        Movie m1 = new Movie("Inception", "Sci-fi");
        m1.movieInfo();
    }
}
