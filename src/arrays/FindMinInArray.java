package arrays;

public class FindMinInArray {

    public static void main(String[] args){

        int[] val = {12,34,54,671,4,67,0};

        int min = val[0];

        for(int i=0;i<val.length;i++){

            if(val[i]<min){
                min=val[i];
            }
        }

        System.out.println("Minimum value in a Array: "+min);
    }
}
