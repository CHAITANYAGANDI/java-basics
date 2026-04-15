package loops;

import java.util.Scanner;

public class PrintNameFiveTimes {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = sc.nextLine();

        for(int i=1;i<=5;i++){

            System.out.println(name);
        }
    }
}
