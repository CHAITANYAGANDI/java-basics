package strings;

import java.util.Scanner;

public class FirstCharacter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a word:");
        String word = sc.nextLine();

        System.out.println("First character: " + word.charAt(0));
    }
}