package typecasting;

import java.util.Scanner;

public class NarrowingExample {

    public static void main(String[] args){


        Scanner sc = new Scanner(System.in);
        double num = sc.nextDouble();

        int intNum = (int) num;

        System.out.println("Original double: "+num);
        System.out.println("Converted int: "+intNum);

    }
}
