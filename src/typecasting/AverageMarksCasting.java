package typecasting;

import java.util.Scanner;

public class AverageMarksCasting {

    public static void main(String[] args){


        Scanner sc = new Scanner(System.in);
        int maths = sc.nextInt();
        int physics = sc.nextInt();
        int chemistry = sc.nextInt();

        int total = maths+physics+chemistry;
        double average = total/3.0;

        System.out.println("Total Marks: "+total);
        System.out.printf("Average Marks: %.2f%n",average);

    }


}
