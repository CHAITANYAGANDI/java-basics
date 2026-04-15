package arrays;

public class CountPositiveNegativeZero {

    public static void main(String[] args){

        int[] val = {12,-12,-15,-71,-98,0,0,0,13,45,56};

        int positiveCount = 0;

        int negativeCount = 0;

        int zeroCount = 0;

        for (int i:val){

            if(i>0){

                positiveCount++;
            } else if (i<0) {
                negativeCount++;
            }

            else{
                zeroCount++;
            }
        }

        System.out.println("Number of Positive values in a Array: "+positiveCount);

        System.out.println("Number of Negative values in a Array: "+negativeCount);

        System.out.println("Number of Zeros in a Array: "+zeroCount);
    }
}
