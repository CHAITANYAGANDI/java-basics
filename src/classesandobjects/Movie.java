package classesandobjects;

public class Movie {

    String name;
    String genre;

    void movieInfo(){

        System.out.println("Movie Name: "+name);
        System.out.println("Movie Genre: "+genre);
    }

    public static void main(String[] args){

        Movie m1 = new Movie();
        m1.name = "Inception";
        m1.genre = "Sci-fi";

        m1.movieInfo();
    }
}
