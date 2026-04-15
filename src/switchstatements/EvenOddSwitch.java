package switchstatements;

import java.util.Scanner;

public class EvenOddSwitch {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number to find even or odd");

        int num = sc.nextInt();

        int evenOdd = num%2;

        switch (evenOdd){

            case 0:
                System.out.println("Even");
                break;
            case 1:
            case -1:
                System.out.println("Odd");
                break;
            default:
                System.out.println("Invalid Input");
        }
    }
}
