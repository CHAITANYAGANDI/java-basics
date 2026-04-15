package operatorsandcalculations;

import java.util.Scanner;

public class StudentTotalMarks {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your 3 subjects marks");

        int firstSubject = sc.nextInt();
        int secondSubject = sc.nextInt();
        int thirdSubject = sc.nextInt();

        int totalMarks = firstSubject+secondSubject+thirdSubject;

        double averageMarks = totalMarks/3.0;

        System.out.println("Total marks of three subjects: "+totalMarks);
        System.out.println("Average marks of three subjects: "+averageMarks);


    }

}
