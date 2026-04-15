package typecasting;

import java.util.Scanner;

public class WideningExample {

    public static void main(String[] args){


        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        double doubleNum = num;

        System.out.println("Integer value: "+num);
        System.out.println("Double value: "+doubleNum);

    }
}
