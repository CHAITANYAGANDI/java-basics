package operatorsandcalculations;

import java.util.Scanner;

public class RectangleArea {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Length and Width to find the area of rectangle");

        double l = sc.nextDouble();
        double w = sc.nextDouble();

        System.out.println("Area of a Rectangle: "+(l*w));


    }



}
