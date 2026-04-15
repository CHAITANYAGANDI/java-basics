package arrays;

public class SumUsingEnhancedFor {

    public static void main(String[] args){

        int[] val = {12,324,45,667};

        int sum = 0;

        for(int i:val){

            sum=sum+i;
        }

        System.out.println("Sum of all values in a Array: "+sum);
    }
}
