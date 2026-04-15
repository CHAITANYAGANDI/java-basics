package operatorsandcalculations;

import java.util.Scanner;

public class RemainderExample {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your two values to find the remainder");

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Remainder of Two numbers: "+(a%b));


    }
}

